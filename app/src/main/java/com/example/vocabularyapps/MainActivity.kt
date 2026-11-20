package com.example.vocabularyapps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vocabularyapps.ui.VocabularyViewModel
import com.example.vocabularyapps.ui.components.CelebrationDialog
import com.example.vocabularyapps.ui.components.DuolingoHeader
import com.example.vocabularyapps.ui.screens.EssayScreen
import com.example.vocabularyapps.ui.screens.FlashcardScreen
import com.example.vocabularyapps.ui.screens.QuizScreen
import com.example.vocabularyapps.ui.screens.StatsScreen
import com.example.vocabularyapps.ui.screens.WordBankScreen
import com.example.vocabularyapps.ui.theme.DuoGreen
import com.example.vocabularyapps.ui.theme.DuolingoVocabTheme

data class NavTabItem(
    val title: String,
    val icon: ImageVector
)

class MainActivity : ComponentActivity() {
    private val viewModel: VocabularyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DuolingoVocabTheme {
                MainAppScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MainAppScreen(viewModel: VocabularyViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    val navTabs = listOf(
        NavTabItem("Cards", Icons.Default.Style),
        NavTabItem("Quiz", Icons.Default.Quiz),
        NavTabItem("Dictionary", Icons.AutoMirrored.Filled.MenuBook),
        NavTabItem("Streak", Icons.Default.BarChart),
        NavTabItem("Essays", Icons.AutoMirrored.Filled.MenuBook)
    )

    if (uiState.showStreakCelebration) {
        CelebrationDialog(
            streakDays = uiState.streakDays,
            dailyGoal = uiState.dailyGoal,
            onDismiss = { viewModel.dismissCelebration() }
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (uiState.currentTab == 3) {
                Box(modifier = Modifier.statusBarsPadding()) {
                    DuolingoHeader(
                        streakDays = uiState.streakDays,
                        wordsStudiedToday = uiState.wordsStudiedToday,
                        dailyGoal = uiState.dailyGoal,
                        masteredCount = uiState.masteredIds.size,
                        totalCount = 200,
                        onStreakClick = { viewModel.selectTab(3) }
                    )
                }
            }
        },
        bottomBar = {
            NavigationBar(
                modifier = Modifier.navigationBarsPadding(),
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                navTabs.forEachIndexed { index, tab ->
                    val isSelected = uiState.currentTab == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { viewModel.selectTab(index) },
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.title,
                                tint = if (isSelected) DuoGreen else Color.Gray
                            )
                        },
                        label = {
                            Text(
                                text = tab.title,
                                fontSize = 10.sp,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis,
                                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                                color = if (isSelected) DuoGreen else Color.Gray
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = DuoGreen.copy(alpha = 0.15f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (uiState.currentTab) {
                0 -> FlashcardScreen(viewModel = viewModel, uiState = uiState)
                1 -> QuizScreen(viewModel = viewModel, uiState = uiState)
                2 -> WordBankScreen(viewModel = viewModel, uiState = uiState)
                3 -> StatsScreen(viewModel = viewModel, uiState = uiState)
                4 -> EssayScreen(viewModel = viewModel, uiState = uiState)
            }
        }
    }
}
