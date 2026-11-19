package com.example.vocabularyapps

import com.example.vocabularyapps.data.VocabularyRepository
import org.junit.Assert.*
import org.junit.Test

class VocabularyRepositoryTest {

    @Test
    fun repository_hasExactly200Words() {
        val list = VocabularyRepository.vocabularyList
        assertEquals(200, list.size)
    }

    @Test
    fun repository_containsRequestedWords() {
        val list = VocabularyRepository.vocabularyList

        val absorb = list.find { it.english.equals("Absorb", ignoreCase = true) }
        assertNotNull("Absorb should be present", absorb)
        assertEquals("Absorber", absorb?.spanish)

        val facilitate = list.find { it.english.equals("Facilitate", ignoreCase = true) }
        assertNotNull("Facilitate should be present", facilitate)
        assertEquals("Facilitar", facilitate?.spanish)

        val uncover = list.find { it.english.equals("Uncover", ignoreCase = true) }
        assertNotNull("Uncover should be present", uncover)
        assertEquals("Descubrir", uncover?.spanish)
    }

    @Test
    fun repository_allEntriesAreValidAndNonEmpty() {
        val list = VocabularyRepository.vocabularyList
        for (item in list) {
            assertTrue("ID should be > 0", item.id > 0)
            assertTrue("English should not be blank", item.english.isNotBlank())
            assertTrue("Spanish should not be blank", item.spanish.isNotBlank())
            assertTrue("Phonetic should not be blank", item.phonetic.isNotBlank())
            assertTrue("Part of speech should not be blank", item.partOfSpeech.isNotBlank())
            assertTrue("Category should not be blank", item.category.isNotBlank())
            assertTrue("Example English should not be blank", item.exampleEnglish.isNotBlank())
            assertTrue("Example Spanish should not be blank", item.exampleSpanish.isNotBlank())
        }
    }

    @Test
    fun repository_hasAllDefinedCategories() {
        val itemCategories = VocabularyRepository.vocabularyList.map { it.category }.toSet()
        val repositoryCategories = VocabularyRepository.categories.filter { it != "All" }.toSet()

        for (cat in itemCategories) {
            assertTrue("Category $cat should be in repository categories list", repositoryCategories.contains(cat))
        }
    }
}
