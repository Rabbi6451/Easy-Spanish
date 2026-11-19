package com.example.vocabularyapps.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.FlipCameraAndroid
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vocabularyapps.data.VocabularyRepository
import com.example.vocabularyapps.ui.UiState
import com.example.vocabularyapps.ui.VocabularyViewModel
import com.example.vocabularyapps.ui.components.FlipCardComponent
import com.example.vocabularyapps.ui.theme.DuoBlue
import com.example.vocabularyapps.ui.theme.DuoGreen
import com.example.vocabularyapps.ui.theme.DuoOrange
import com.example.vocabularyapps.ui.theme.DuoYellow

@Composable
fun FlashcardScreen(
    viewModel: VocabularyViewModel,
    uiState: UiState
) {
    val currentItem = viewModel.getCurrentFlashcard()
    val filteredList = viewModel.getFilteredVocabularyList()
    val totalInList = filteredList.size
    val currentIndex = if (totalInList > 0) (uiState.flashcardIndex.coerceIn(0, totalInList - 1)) + 1 else 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top Day Streak Banner - Round Pill Shape
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(CircleShape)
                .background(DuoOrange.copy(alpha = 0.12f))
                .clickable { viewModel.selectTab(3) }
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocalFireDepartment,
                    contentDescription = "Streak",
                    tint = DuoOrange,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.size(6.dp))
                Text(
                    text = "🔥 ${uiState.streakDays} Day Streak Active",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    color = DuoOrange
                )
            }

            Text(
                text = "Best: ${uiState.bestStreak}d ➔",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = DuoOrange.copy(alpha = 0.8f)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Horizontal Category Chips - Round Pill Shapes
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Category:",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                modifier = Modifier.padding(bottom = 4.dp)
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 2.dp)
            ) {
                items(VocabularyRepository.categories) { category ->
                    val isSelected = uiState.selectedCategory == category
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (isSelected) DuoGreen else Color.LightGray.copy(alpha = 0.25f))
                            .clickable { viewModel.selectCategory(category) }
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = category,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Progress Text
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Card $currentIndex of $totalInList",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = DuoBlue
            )

            if (uiState.selectedCategory != "All") {
                Text(
                    text = uiState.selectedCategory,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = DuoOrange
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Main Flip Card View
        if (currentItem != null) {
            val isMastered = uiState.masteredIds.contains(currentItem.id)
            val isBookmarked = uiState.bookmarkedIds.contains(currentItem.id)

            FlipCardComponent(
                item = currentItem,
                isFlipped = uiState.isCardFlipped,
                isMastered = isMastered,
                isBookmarked = isBookmarked,
                onCardClick = { viewModel.flipCard() },
                onSpeakClick = { viewModel.speakCurrentSpanishWord(currentItem.spanish) },
                onToggleMastered = { viewModel.toggleMasteredCurrentCard() },
                onToggleBookmarked = { viewModel.toggleBookmarked(currentItem) },
                modifier = Modifier.weight(1f)
            )
        } else {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                shape = RoundedCornerShape(36.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "No cards found for selected filter.",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Navigation Controls Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Previous Button
            Button(
                onClick = { viewModel.previousFlashcard() },
                colors = ButtonDefaults.buttonColors(containerColor = DuoBlue),
                shape = CircleShape,
                modifier = Modifier.size(54.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Previous",
                    tint = Color.White
                )
            }

            // Speak Spanish Audio Button
            Button(
                onClick = { viewModel.speakCurrentSpanishWord() },
                colors = ButtonDefaults.buttonColors(containerColor = DuoGreen.copy(alpha = 0.15f)),
                shape = CircleShape,
                modifier = Modifier.size(54.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = "Pronounce",
                    tint = DuoGreen
                )
            }

            // Flip Button
            Button(
                onClick = { viewModel.flipCard() },
                colors = ButtonDefaults.buttonColors(containerColor = DuoOrange),
                shape = CircleShape,
                modifier = Modifier.size(62.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.FlipCameraAndroid,
                    contentDescription = "Flip",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            // Toggle Mastered Star Button
            val isCurrentMastered = currentItem != null && uiState.masteredIds.contains(currentItem.id)
            Button(
                onClick = { viewModel.toggleMasteredCurrentCard() },
                colors = ButtonDefaults.buttonColors(containerColor = if (isCurrentMastered) DuoYellow else Color.LightGray.copy(alpha = 0.3f)),
                shape = CircleShape,
                modifier = Modifier.size(54.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Mastered",
                    tint = if (isCurrentMastered) Color.White else Color.Gray
                )
            }

            // Next Button
            Button(
                onClick = { viewModel.nextFlashcard() },
                colors = ButtonDefaults.buttonColors(containerColor = DuoBlue),
                shape = CircleShape,
                modifier = Modifier.size(54.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Next",
                    tint = Color.White
                )
            }
        }
    }
}
