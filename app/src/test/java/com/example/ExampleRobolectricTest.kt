package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.eddirasa.EddirasaDataset
import com.example.data.repository.LocalKnowledgeTeacherProvider
import com.example.domain.models.Branch
import com.example.domain.models.TeacherMode
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `test app name resource is BAC Teacher`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("BAC Teacher", appName)
    }

    @Test
    fun `test curriculum projects dataset integrity`() {
        val projects = EddirasaDataset.curriculumProjects
        assertEquals(3, projects.size)
        assertTrue(projects.any { it.title.contains("Histoire", ignoreCase = true) })
        assertTrue(projects.any { it.title.contains("Argumentatif", ignoreCase = true) })
        assertTrue(projects.any { it.title.contains("Appel", ignoreCase = true) })

        val allLessons = projects.flatMap { it.units.flatMap { u -> u.lessons } }
        assertTrue(allLessons.isNotEmpty())
        assertTrue(allLessons.all { it.objectives.isNotEmpty() })
        assertTrue(allLessons.all { it.bacTips.isNotEmpty() })
    }

    @Test
    fun `test offline AI teacher provider responses`() = runBlocking {
        val provider = LocalKnowledgeTeacherProvider()
        val response = provider.getResponse(
            prompt = "Explique-moi la visée communicative du texte d'histoire",
            mode = TeacherMode.TEACH,
            branch = Branch.SCIENTIFIC
        )

        assertNotNull(response.answer)
        assertTrue(response.answer.isNotEmpty())
        assertTrue(response.sources.isNotEmpty())
        assertEquals("eddirasa.com (3AS)", response.sources.first().sourceSite)
    }

    @Test
    fun `test branches definitions`() {
        val branches = Branch.entries
        assertEquals(6, branches.size)
        assertTrue(branches.any { it.code == "SE" })
        assertTrue(branches.any { it.code == "M" })
        assertTrue(branches.any { it.code == "TM" })
        assertTrue(branches.any { it.code == "GE" })
        assertTrue(branches.any { it.code == "LP" })
        assertTrue(branches.any { it.code == "LE" })
    }

    @Test
    fun `test quizzes dataset has questions and explanations`() {
        val quizzes = EddirasaDataset.sampleQuizzes
        assertTrue(quizzes.isNotEmpty())
        val firstQuiz = quizzes.first()
        assertTrue(firstQuiz.questions.isNotEmpty())
        firstQuiz.questions.forEach { q ->
            assertTrue(q.options.size >= 3)
            assertTrue(q.correctOptionIndex in q.options.indices)
            assertTrue(q.explanation.isNotEmpty())
        }
    }

    @Test
    fun `test bac archive subjects dataset integrity`() {
        val archives = com.example.data.eddirasa.BacArchiveAndStudyDataset.bacArchiveSubjects
        assertTrue(archives.isNotEmpty())
        assertTrue(archives.any { it.year == 2024 })
        assertTrue(archives.all { it.title1.isNotEmpty() && it.title2.isNotEmpty() })
    }

    @Test
    fun `test flashcard decks have cards with explanations and bac tips`() {
        val decks = com.example.data.eddirasa.BacArchiveAndStudyDataset.flashcardDecks
        assertTrue(decks.isNotEmpty())
        decks.forEach { deck ->
            assertTrue(deck.cards.isNotEmpty())
            deck.cards.forEach { card ->
                assertTrue(card.frontFrench.isNotEmpty())
                assertTrue(card.backArabic.isNotEmpty())
                assertTrue(card.bacTip.isNotEmpty())
            }
        }
    }
}
