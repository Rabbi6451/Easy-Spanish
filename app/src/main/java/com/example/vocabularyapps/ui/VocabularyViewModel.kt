package com.example.vocabularyapps.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.vocabularyapps.data.EssayItem
import com.example.vocabularyapps.data.EssayRepository
import com.example.vocabularyapps.data.UserPreferences
import com.example.vocabularyapps.data.VocabularyFirestoreService
import com.example.vocabularyapps.data.VocabularyItem
import com.example.vocabularyapps.data.VocabularyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizQuestion(
    val item: VocabularyItem,
    val options: List<String>,
    val correctIndex: Int
)

data class UiState(
    val currentTab: Int = 0, // 0: Flashcards, 1: Quiz, 2: Word Bank, 3: Stats, 4: Essays
    val selectedCategory: String = "All",
    val searchQuery: String = "",
    val filterMasteredOnly: Boolean = false,
    val filterBookmarkedOnly: Boolean = false,

    // Vocabulary & Essays List (Firestore / Local)
    val vocabularyList: List<VocabularyItem> = VocabularyRepository.vocabularyList,
    val essayList: List<EssayItem> = EssayRepository.essayList,

    // Flashcard State
    val flashcardIndex: Int = 0,
    val isCardFlipped: Boolean = false,

    // Quiz State
    val quizTargetCount: Int = 10, // Default 10 questions per quiz session
    val quizCurrentQuestionNumber: Int = 1,
    val currentQuizQuestion: QuizQuestion? = null,
    val selectedQuizAnswerIndex: Int? = null,
    val isAnswerSubmitted: Boolean = false,
    val isAnswerCorrect: Boolean? = null,
    val quizScore: Int = 0,
    val isQuizFinished: Boolean = false,

    // User Progress & Stats
    val streakDays: Int = 1,
    val bestStreak: Int = 1,
    val wordsStudiedToday: Int = 0,
    val dailyGoal: Int = 10,
    val masteredIds: Set<Int> = emptySet(),
    val bookmarkedIds: Set<Int> = emptySet(),
    val showStreakCelebration: Boolean = false
)

class VocabularyViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = UserPreferences(application)
    private val ttsHelper = TtsHelper(application)
    private val firestoreService = VocabularyFirestoreService()

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        loadUserData()
        startNewQuizSession(10)
    }

    private fun loadUserData() {
        prefs.checkAndUpdateStreak()
        _uiState.update {
            it.copy(
                streakDays = prefs.getStreakDays(),
                bestStreak = prefs.getBestStreak(),
                wordsStudiedToday = prefs.getWordsStudiedToday(),
                dailyGoal = prefs.getDailyGoal(),
                masteredIds = prefs.getMasteredIds(),
                bookmarkedIds = prefs.getBookmarkedIds()
            )
        }

        viewModelScope.launch {
            val fetchedWords = firestoreService.fetchVocabulary()
            val fetchedEssays = firestoreService.fetchEssays()
            _uiState.update {
                it.copy(
                    vocabularyList = if (fetchedWords.isNotEmpty()) fetchedWords else it.vocabularyList,
                    essayList = if (fetchedEssays.isNotEmpty()) fetchedEssays else it.essayList
                )
            }
            generateNewQuizQuestion()
        }
    }

    fun selectTab(tabIndex: Int) {
        _uiState.update { it.copy(currentTab = tabIndex) }
    }

    fun selectCategory(category: String) {
        _uiState.update {
            it.copy(
                selectedCategory = category,
                flashcardIndex = 0,
                isCardFlipped = false
            )
        }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun toggleMasteredFilter() {
        _uiState.update { it.copy(filterMasteredOnly = !it.filterMasteredOnly) }
    }

    fun toggleBookmarkedFilter() {
        _uiState.update { it.copy(filterBookmarkedOnly = !it.filterBookmarkedOnly) }
    }

    fun getFilteredVocabularyList(): List<VocabularyItem> {
        val state = _uiState.value
        return state.vocabularyList.filter { item ->
            val matchesCategory = (state.selectedCategory == "All" || item.category == state.selectedCategory)
            val matchesSearch = state.searchQuery.isBlank() ||
                    item.english.contains(state.searchQuery, ignoreCase = true) ||
                    item.spanish.contains(state.searchQuery, ignoreCase = true)
            val matchesMastered = !state.filterMasteredOnly || state.masteredIds.contains(item.id)
            val matchesBookmarked = !state.filterBookmarkedOnly || state.bookmarkedIds.contains(item.id)

            matchesCategory && matchesSearch && matchesMastered && matchesBookmarked
        }
    }

    fun getCurrentFlashcard(): VocabularyItem? {
        val list = getFilteredVocabularyList()
        if (list.isEmpty()) return null
        val safeIndex = _uiState.value.flashcardIndex.coerceIn(0, list.size - 1)
        return list[safeIndex]
    }

    fun flipCard() {
        _uiState.update { it.copy(isCardFlipped = !it.isCardFlipped) }
    }

    fun nextFlashcard() {
        val list = getFilteredVocabularyList()
        if (list.isEmpty()) return
        val nextIdx = (_uiState.value.flashcardIndex + 1) % list.size
        _uiState.update {
            it.copy(
                flashcardIndex = nextIdx,
                isCardFlipped = false
            )
        }
        recordStudyProgress()
    }

    fun previousFlashcard() {
        val list = getFilteredVocabularyList()
        if (list.isEmpty()) return
        var prevIdx = _uiState.value.flashcardIndex - 1
        if (prevIdx < 0) prevIdx = list.size - 1
        _uiState.update {
            it.copy(
                flashcardIndex = prevIdx,
                isCardFlipped = false
            )
        }
    }

    fun toggleMasteredCurrentCard() {
        val currentCard = getCurrentFlashcard() ?: return
        val isNowMastered = prefs.toggleMastered(currentCard.id)
        _uiState.update {
            it.copy(masteredIds = prefs.getMasteredIds())
        }
        if (isNowMastered) {
            recordStudyProgress()
        }
    }

    fun toggleBookmarked(item: VocabularyItem) {
        prefs.toggleBookmarked(item.id)
        _uiState.update {
            it.copy(bookmarkedIds = prefs.getBookmarkedIds())
        }
    }

    private fun recordStudyProgress() {
        prefs.recordCardStudied()
        val newStudiedToday = prefs.getWordsStudiedToday()
        val dailyGoal = prefs.getDailyGoal()

        var showCelebration = false
        if (newStudiedToday == dailyGoal) {
            showCelebration = true
        }

        _uiState.update {
            it.copy(
                wordsStudiedToday = newStudiedToday,
                streakDays = prefs.getStreakDays(),
                bestStreak = prefs.getBestStreak(),
                showStreakCelebration = showCelebration
            )
        }
    }

    fun dismissCelebration() {
        _uiState.update { it.copy(showStreakCelebration = false) }
    }

    fun speakCurrentSpanishWord(text: String? = null) {
        val spanishText = text ?: getCurrentFlashcard()?.spanish
        if (!spanishText.isNullOrBlank()) {
            ttsHelper.speakSpanish(spanishText)
        }
    }

    // Quiz Functions
    fun startNewQuizSession(targetCount: Int = _uiState.value.quizTargetCount) {
        _uiState.update {
            it.copy(
                quizTargetCount = targetCount,
                quizCurrentQuestionNumber = 1,
                quizScore = 0,
                isQuizFinished = false
            )
        }
        generateNewQuizQuestion()
    }

    fun generateNewQuizQuestion() {
        val allItems = _uiState.value.vocabularyList
        if (allItems.size < 4) return

        val currentTarget = allItems.random()
        val wrongOptions = allItems.filter { it.id != currentTarget.id }.shuffled().take(3).map { it.spanish }
        val optionsList = (wrongOptions + currentTarget.spanish).shuffled()
        val correctIdx = optionsList.indexOf(currentTarget.spanish)

        _uiState.update {
            it.copy(
                currentQuizQuestion = QuizQuestion(currentTarget, optionsList, correctIdx),
                selectedQuizAnswerIndex = null,
                isAnswerSubmitted = false,
                isAnswerCorrect = null
            )
        }
    }

    fun selectQuizAnswer(index: Int) {
        if (_uiState.value.isAnswerSubmitted) return
        _uiState.update { it.copy(selectedQuizAnswerIndex = index) }
    }

    fun submitQuizAnswer() {
        val state = _uiState.value
        val question = state.currentQuizQuestion ?: return
        val selectedIdx = state.selectedQuizAnswerIndex ?: return
        if (state.isAnswerSubmitted) return

        val isCorrect = selectedIdx == question.correctIndex
        val newScore = if (isCorrect) state.quizScore + 1 else state.quizScore

        _uiState.update {
            it.copy(
                isAnswerSubmitted = true,
                isAnswerCorrect = isCorrect,
                quizScore = newScore
            )
        }

        if (isCorrect) {
            recordStudyProgress()
            speakCurrentSpanishWord(question.item.spanish)
        }
    }

    fun nextQuizQuestion() {
        val state = _uiState.value
        if (state.quizCurrentQuestionNumber >= state.quizTargetCount) {
            _uiState.update { it.copy(isQuizFinished = true) }
        } else {
            _uiState.update { it.copy(quizCurrentQuestionNumber = state.quizCurrentQuestionNumber + 1) }
            generateNewQuizQuestion()
        }
    }

    fun resetProgressData() {
        prefs.resetProgress()
        loadUserData()
        _uiState.update {
            it.copy(
                flashcardIndex = 0,
                isCardFlipped = false
            )
        }
        startNewQuizSession(10)
    }

    override fun onCleared() {
        super.onCleared()
        ttsHelper.shutdown()
    }
}
