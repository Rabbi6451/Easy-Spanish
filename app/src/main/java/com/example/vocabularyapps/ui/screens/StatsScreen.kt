package com.example.vocabularyapps.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vocabularyapps.data.VocabularyRepository
import com.example.vocabularyapps.ui.UiState
import com.example.vocabularyapps.ui.VocabularyViewModel
import com.example.vocabularyapps.ui.theme.DuoBlue
import com.example.vocabularyapps.ui.theme.DuoGreen
import com.example.vocabularyapps.ui.theme.DuoOrange
import com.example.vocabularyapps.ui.theme.DuoPurple
import com.example.vocabularyapps.ui.theme.DuoRed
import com.example.vocabularyapps.ui.theme.DuoYellow
import com.example.vocabularyapps.ui.theme.DuolingoVocabTheme

@Composable
fun StatsScreen(
    viewModel: VocabularyViewModel,
    uiState: UiState
) {
    StatsScreen(
        streakDays = uiState.streakDays,
        bestStreak = uiState.bestStreak,
        wordsStudiedToday = uiState.wordsStudiedToday,
        dailyGoal = uiState.dailyGoal,
        masteredIds = uiState.masteredIds,
        onResetProgress = { viewModel.resetProgressData() }
    )
}

@Composable
fun StatsScreen(
    streakDays: Int,
    bestStreak: Int,
    wordsStudiedToday: Int,
    dailyGoal: Int,
    masteredIds: Set<Int>,
    onResetProgress: () -> Unit
) {
    var showResetDialog by remember { mutableStateOf(false) }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Progress & Streak?") },
            text = { Text("Are you sure you want to reset your daily streak, mastered words, and studied statistics? This action cannot be undone.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DuoRed)
                ) {
                    Text("Reset Everything", color = Color.White)
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Day Streak Main Container
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(DuoOrange.copy(alpha = 0.12f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "🔥 DAY STREAK",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        color = DuoOrange
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "$streakDays Days Strong!",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Best Streak Record: $bestStreak Days",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(DuoOrange)
                        .padding(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocalFireDepartment,
                        contentDescription = "Flame",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }
        }

        // Daily Goal Target Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Goal",
                            tint = DuoBlue,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Daily Study Goal",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Text(
                        text = "$wordsStudiedToday / $dailyGoal Words",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DuoBlue
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                val goalProgress = (wordsStudiedToday.toFloat() / dailyGoal.toFloat()).coerceIn(0f, 1f)
                LinearProgressIndicator(
                    progress = { goalProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(CircleShape),
                    color = DuoBlue,
                    trackColor = DuoBlue.copy(alpha = 0.15f),
                )
            }
        }

        // Total Vocabulary Mastery Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Mastery",
                            tint = DuoYellow,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Total Words Mastered",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Text(
                        text = "${masteredIds.size} / 200",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DuoGreen
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                val masteryProgress = (masteredIds.size.toFloat() / 200f).coerceIn(0f, 1f)
                LinearProgressIndicator(
                    progress = { masteryProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(CircleShape),
                    color = DuoGreen,
                    trackColor = DuoGreen.copy(alpha = 0.15f),
                )
            }
        }

        // Category Breakdown Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = "Category Progress",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(14.dp))

                val categories = VocabularyRepository.categories.filter { it != "All" }
                categories.forEach { cat ->
                    val catItems = VocabularyRepository.vocabularyList.filter { it.category == cat }
                    val masteredInCat = catItems.count { masteredIds.contains(it.id) }
                    val fraction = if (catItems.isNotEmpty()) masteredInCat.toFloat() / catItems.size.toFloat() else 0f

                    Column(modifier = Modifier.padding(vertical = 6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = cat,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "$masteredInCat / ${catItems.size}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = DuoPurple
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { fraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = DuoPurple,
                            trackColor = DuoPurple.copy(alpha = 0.15f),
                        )
                    }
                }
            }
        }

        // Reset Button
        OutlinedButton(
            onClick = { showResetDialog = true },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = DuoRed),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(imageVector = Icons.Default.Refresh, contentDescription = "Reset")
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Reset All Progress Data", fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StatsScreenPreview() {
    DuolingoVocabTheme {
        StatsScreen(
            streakDays = 5,
            bestStreak = 12,
            wordsStudiedToday = 15,
            dailyGoal = 20,
            masteredIds = setOf(1, 2, 3, 4, 5),
            onResetProgress = {}
        )
    }
}
