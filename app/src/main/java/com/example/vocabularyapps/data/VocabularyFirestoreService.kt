package com.example.vocabularyapps.data

import android.util.Log
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class VocabularyFirestoreService {
    private val db = FirebaseFirestore.getInstance()

    suspend fun fetchVocabulary(): List<VocabularyItem> {
        return try {
            val snapshot = db.collection("vocabulary")
                .limit(1000)
                .get()
                .await()

            if (snapshot.isEmpty) {
                seedVocabularyToFirestore()
                VocabularyRepository.vocabularyList
            } else {
                snapshot.documents.mapNotNull { doc: DocumentSnapshot ->
                    try {
                        VocabularyItem(
                            id = doc.getLong("id")?.toInt() ?: 0,
                            english = doc.getString("english") ?: "",
                            spanish = doc.getString("spanish") ?: "",
                            phonetic = doc.getString("phonetic") ?: "",
                            partOfSpeech = doc.getString("partOfSpeech") ?: "",
                            exampleEnglish = doc.getString("exampleEnglish") ?: "",
                            exampleSpanish = doc.getString("exampleSpanish") ?: "",
                            category = doc.getString("category") ?: "Actions & Verbs"
                        )
                    } catch (e: Exception) {
                        null
                    }
                }.ifEmpty { VocabularyRepository.vocabularyList }
            }
        } catch (e: Exception) {
            Log.e("FirestoreService", "Error fetching vocabulary: ${e.message}", e)
            seedVocabularyToFirestore()
            VocabularyRepository.vocabularyList
        }
    }

    suspend fun seedVocabularyToFirestore() {
        try {
            val batch = db.batch()
            VocabularyRepository.vocabularyList.forEach { item ->
                val docRef = db.collection("vocabulary").document(item.id.toString())
                val map = mapOf(
                    "id" to item.id,
                    "english" to item.english,
                    "spanish" to item.spanish,
                    "phonetic" to item.phonetic,
                    "partOfSpeech" to item.partOfSpeech,
                    "exampleEnglish" to item.exampleEnglish,
                    "exampleSpanish" to item.exampleSpanish,
                    "category" to item.category
                )
                batch.set(docRef, map)
            }
            batch.commit().await()
            Log.d("FirestoreService", "Successfully seeded vocabulary to Firestore!")
        } catch (e: Exception) {
            Log.e("FirestoreService", "Error seeding vocabulary: ${e.message}", e)
        }
    }

    suspend fun fetchEssays(): List<EssayItem> {
        return try {
            val snapshot = db.collection("essays")
                .limit(100)
                .get()
                .await()

            if (snapshot.isEmpty) {
                seedEssaysToFirestore()
                EssayRepository.essayList
            } else {
                snapshot.documents.mapNotNull { doc: DocumentSnapshot ->
                    try {
                        EssayItem(
                            id = doc.getLong("id")?.toInt() ?: 0,
                            level = doc.getString("level") ?: "A1",
                            titleSpanish = doc.getString("titleSpanish") ?: "",
                            titleEnglish = doc.getString("titleEnglish") ?: "",
                            contentSpanish = doc.getString("contentSpanish") ?: "",
                            contentEnglish = doc.getString("contentEnglish") ?: ""
                        )
                    } catch (e: Exception) {
                        null
                    }
                }.ifEmpty { EssayRepository.essayList }
            }
        } catch (e: Exception) {
            Log.e("FirestoreService", "Error fetching essays: ${e.message}", e)
            seedEssaysToFirestore()
            EssayRepository.essayList
        }
    }

    suspend fun seedEssaysToFirestore() {
        try {
            val batch = db.batch()
            EssayRepository.essayList.forEach { essay ->
                val docRef = db.collection("essays").document(essay.id.toString())
                val map = mapOf(
                    "id" to essay.id,
                    "level" to essay.level,
                    "titleSpanish" to essay.titleSpanish,
                    "titleEnglish" to essay.titleEnglish,
                    "contentSpanish" to essay.contentSpanish,
                    "contentEnglish" to essay.contentEnglish
                )
                batch.set(docRef, map)
            }
            batch.commit().await()
            Log.d("FirestoreService", "Successfully seeded essays to Firestore!")
        } catch (e: Exception) {
            Log.e("FirestoreService", "Error seeding essays: ${e.message}", e)
        }
    }
}
