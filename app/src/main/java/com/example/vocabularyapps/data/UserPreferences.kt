package com.example.vocabularyapps.data

import android.content.Context
import android.content.SharedPreferences
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class UserPreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("duo_vocab_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_LAST_ACTIVE_DATE = "last_active_date"
        private const val KEY_STREAK_DAYS = "streak_days"
        private const val KEY_BEST_STREAK = "best_streak"
        private const val KEY_STUDIED_TODAY = "studied_today"
        private const val KEY_DAILY_GOAL = "daily_goal"
        private const val KEY_MASTERED_IDS = "mastered_ids"
        private const val KEY_BOOKMARKED_IDS = "bookmarked_ids"
    }

    init {
        checkAndUpdateStreak()
    }

    private fun getTodayDateString(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(Date())
    }

    private fun getYesterdayDateString(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val yesterday = Date(System.currentTimeMillis() - 24 * 60 * 60 * 1000)
        return sdf.format(yesterday)
    }

    fun checkAndUpdateStreak() {
        val today = getTodayDateString()
        val yesterday = getYesterdayDateString()
        val lastActive = prefs.getString(KEY_LAST_ACTIVE_DATE, "") ?: ""
        var currentStreak = prefs.getInt(KEY_STREAK_DAYS, 0)

        if (lastActive != today) {
            if (lastActive == yesterday) {
                // Continued streak from yesterday, will increment when they study first card today
            } else if (lastActive.isEmpty()) {
                // First time launching app
                currentStreak = 1
                prefs.edit().putInt(KEY_STREAK_DAYS, 1).apply()
            } else {
                // Missed one or more days -> reset streak
                currentStreak = 1
                prefs.edit().putInt(KEY_STREAK_DAYS, 1).apply()
            }

            // Reset today's count
            prefs.edit()
                .putString(KEY_LAST_ACTIVE_DATE, today)
                .putInt(KEY_STUDIED_TODAY, 0)
                .apply()
        } else {
            if (currentStreak == 0) {
                currentStreak = 1
                prefs.edit().putInt(KEY_STREAK_DAYS, 1).apply()
            }
        }

        updateBestStreak(currentStreak)
    }

    fun recordCardStudied() {
        val today = getTodayDateString()
        val lastActive = prefs.getString(KEY_LAST_ACTIVE_DATE, "") ?: ""
        if (lastActive != today) {
            checkAndUpdateStreak()
        }

        val studiedToday = getWordsStudiedToday() + 1
        val currentStreak = getStreakDays()

        var bestStreak = getBestStreak()
        if (currentStreak > bestStreak) {
            bestStreak = currentStreak
        }

        prefs.edit()
            .putInt(KEY_STUDIED_TODAY, studiedToday)
            .putInt(KEY_BEST_STREAK, bestStreak)
            .apply()
    }

    fun incrementStreakIfNewDay() {
        val currentStreak = getStreakDays() + 1
        val bestStreak = maxOf(currentStreak, getBestStreak())
        prefs.edit()
            .putInt(KEY_STREAK_DAYS, currentStreak)
            .putInt(KEY_BEST_STREAK, bestStreak)
            .apply()
    }

    fun getStreakDays(): Int = prefs.getInt(KEY_STREAK_DAYS, 1)

    fun getBestStreak(): Int = prefs.getInt(KEY_BEST_STREAK, 1)

    private fun updateBestStreak(streak: Int) {
        val best = getBestStreak()
        if (streak > best) {
            prefs.edit().putInt(KEY_BEST_STREAK, streak).apply()
        }
    }

    fun getWordsStudiedToday(): Int = prefs.getInt(KEY_STUDIED_TODAY, 0)

    fun getDailyGoal(): Int = prefs.getInt(KEY_DAILY_GOAL, 10)

    fun setDailyGoal(goal: Int) {
        prefs.edit().putInt(KEY_DAILY_GOAL, goal).apply()
    }

    fun getMasteredIds(): Set<Int> {
        return prefs.getStringSet(KEY_MASTERED_IDS, emptySet())
            ?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()
    }

    fun toggleMastered(id: Int): Boolean {
        val current = getMasteredIds().toMutableSet()
        val isNowMastered = if (current.contains(id)) {
            current.remove(id)
            false
        } else {
            current.add(id)
            true
        }
        prefs.edit().putStringSet(KEY_MASTERED_IDS, current.map { it.toString() }.toSet()).apply()
        return isNowMastered
    }

    fun getBookmarkedIds(): Set<Int> {
        return prefs.getStringSet(KEY_BOOKMARKED_IDS, emptySet())
            ?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()
    }

    fun toggleBookmarked(id: Int): Boolean {
        val current = getBookmarkedIds().toMutableSet()
        val isNowBookmarked = if (current.contains(id)) {
            current.remove(id)
            false
        } else {
            current.add(id)
            true
        }
        prefs.edit().putStringSet(KEY_BOOKMARKED_IDS, current.map { it.toString() }.toSet()).apply()
        return isNowBookmarked
    }

    fun resetProgress() {
        prefs.edit().clear().apply()
        checkAndUpdateStreak()
    }
}
