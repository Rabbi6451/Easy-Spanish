package com.example.vocabularyapps.data

import android.content.Context
import android.content.SharedPreferences
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class UserPreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("duo_vocab_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_LAST_STUDIED_DATE = "last_studied_date"
        private const val KEY_LAST_CHECKED_DATE = "last_checked_date"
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
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return sdf.format(cal.time)
    }

    fun checkAndUpdateStreak() {
        val today = getTodayDateString()
        val yesterday = getYesterdayDateString()
        val lastChecked = prefs.getString(KEY_LAST_CHECKED_DATE, "") ?: ""
        val lastStudied = prefs.getString(KEY_LAST_STUDIED_DATE, "") ?: ""
        var currentStreak = prefs.getInt(KEY_STREAK_DAYS, 0)

        // Reset today's studied count if calendar day has changed
        if (lastChecked != today) {
            prefs.edit()
                .putString(KEY_LAST_CHECKED_DATE, today)
                .putInt(KEY_STUDIED_TODAY, 0)
                .apply()
        }

        // Check if user missed a day
        if (lastStudied.isNotEmpty() && lastStudied != today && lastStudied != yesterday) {
            // User missed yesterday -> reset streak to 0
            currentStreak = 0
            prefs.edit().putInt(KEY_STREAK_DAYS, 0).apply()
        }

        updateBestStreak(currentStreak)
    }

    fun recordCardStudied() {
        val today = getTodayDateString()
        val yesterday = getYesterdayDateString()
        val lastStudied = prefs.getString(KEY_LAST_STUDIED_DATE, "") ?: ""
        var currentStreak = prefs.getInt(KEY_STREAK_DAYS, 0)

        val studiedToday = getWordsStudiedToday() + 1

        // If studying for the first time today
        if (lastStudied != today) {
            if (lastStudied == yesterday) {
                // Studied yesterday -> streak continues (+1)
                currentStreak += 1
            } else {
                // First study ever or missed days -> start new 1-day streak
                currentStreak = 1
            }

            val bestStreak = maxOf(currentStreak, getBestStreak())
            prefs.edit()
                .putString(KEY_LAST_STUDIED_DATE, today)
                .putInt(KEY_STREAK_DAYS, currentStreak)
                .putInt(KEY_BEST_STREAK, bestStreak)
                .apply()
        }

        var bestStreak = getBestStreak()
        if (currentStreak > bestStreak) {
            bestStreak = currentStreak
        }

        prefs.edit()
            .putInt(KEY_STUDIED_TODAY, studiedToday)
            .putInt(KEY_BEST_STREAK, bestStreak)
            .apply()
    }

    fun getStreakDays(): Int = prefs.getInt(KEY_STREAK_DAYS, 0)

    fun getBestStreak(): Int = prefs.getInt(KEY_BEST_STREAK, 0)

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
