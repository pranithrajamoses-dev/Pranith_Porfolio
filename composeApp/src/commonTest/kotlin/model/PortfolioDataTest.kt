package model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PortfolioDataTest {

    @Test
    fun navItemsPointToExpectedSections() {
        val targets = PortfolioData.navItems.map { it.targetSection }
        assertEquals(
            listOf("about", "skills", "experience", "projects", "resume", "contact"),
            targets
        )
    }

    @Test
    fun verifiedProjectsAndExperiencesArePopulated() {
        assertEquals(5, PortfolioData.projects.size)
        assertEquals(2, PortfolioData.experiences.size)
        assertEquals(9, PortfolioData.skillCategories.size)
        assertEquals(4, PortfolioData.metrics.size)

        PortfolioData.projects.forEach { project ->
            assertTrue(project.title.isNotBlank(), "Project title must not be blank")
            assertTrue(project.summary.isNotBlank(), "Project summary must not be blank")
            assertTrue(project.highlights.isNotEmpty(), "Project highlights must not be empty")
            assertTrue(project.techChips.isNotEmpty(), "Project techChips must not be empty")
        }

        PortfolioData.experiences.forEach { exp ->
            assertTrue(exp.company.isNotBlank())
            assertTrue(exp.role.isNotBlank())
            assertTrue(exp.bulletPoints.isNotEmpty())
        }
    }

    @Test
    fun portfolioCopyExcludesUnsupportedClaimsAndSensitiveIdentifiers() {
        val allText = buildString {
            PortfolioData.metrics.forEach { appendLine("${it.label} ${it.value}") }
            PortfolioData.projects.forEach {
                appendLine(it.title)
                appendLine(it.summary)
                it.highlights.forEach(::appendLine)
            }
            PortfolioData.experiences.forEach {
                appendLine("${it.company} ${it.role} ${it.period}")
                it.bulletPoints.forEach(::appendLine)
            }
        }.lowercase()

        val forbiddenPhrases = listOf(
            "predictive maintenance",
            "offline-first",
            "cloud sync",
            "token validation",
            "avc-defense.com",
            "192.168."
        )

        forbiddenPhrases.forEach { phrase ->
            assertFalse(
                allText.contains(phrase),
                "Portfolio copy must not contain '$phrase'"
            )
        }
    }
}
