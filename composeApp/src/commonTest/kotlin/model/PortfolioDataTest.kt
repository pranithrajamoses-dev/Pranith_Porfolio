package model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class PortfolioDataTest {

    @Test
    fun navItemsPointToExpectedSections() {
        val targets = PortfolioData.navItems.map { it.targetSection }
        assertEquals(
            listOf("home", "about", "skills", "experience", "projects", "resume", "contact"),
            targets
        )
    }

    @Test
    fun verifiedContentIsPopulated() {
        assertEquals(5, PortfolioData.projects.size)
        assertEquals(2, PortfolioData.experiences.size)
        assertEquals(8, PortfolioData.skillCategories.size)
        assertEquals(3, PortfolioData.aboutParagraphs.size)

        PortfolioData.projects.forEach { project ->
            assertTrue(project.title.isNotBlank(), "Project title must not be blank")
            assertTrue(project.summary.isNotBlank(), "Project summary must not be blank")
            assertTrue(project.responsibilities.isNotEmpty(), "Project responsibilities must not be empty")
            assertTrue(project.techChips.isNotEmpty(), "Project tech tags must not be empty")
        }
        assertEquals(
            PortfolioData.projects.indices.map { (it + 1).toString().padStart(2, '0') },
            PortfolioData.projects.map { it.number }
        )

        PortfolioData.experiences.forEach { exp ->
            assertTrue(exp.company.isNotBlank())
            assertTrue(exp.role.isNotBlank())
            assertTrue(exp.bulletPoints.isNotEmpty())
        }
        assertEquals(1, PortfolioData.experiences.count { it.isCurrent }, "Exactly one role is current")
    }

    @Test
    fun experienceMatchesVerifiedRolesAndDates() {
        val (avc, ascending) = PortfolioData.experiences
        assertEquals("AVC Defense", avc.company)
        assertEquals("Software Engineer", avc.role)
        assertEquals("December 2024 – Present", avc.period)
        assertEquals("Ascending Software", ascending.company)
        assertEquals("Android Developer", ascending.role)
        assertEquals("April 2022 – November 2024", ascending.period)
    }

    @Test
    fun skillsUseNoRatingsOrPercentages() {
        PortfolioData.skillCategories.forEach { category ->
            (listOf(category.categoryName) + category.skills).forEach { text ->
                assertFalse(text.contains('%'), "Skill text must not contain a percentage: '$text'")
                assertFalse(text.lowercase().contains("proficien"), "Skill text must not rate proficiency: '$text'")
            }
        }
    }

    @Test
    fun contactLinksAreWellFormed() {
        val channels = PortfolioData.contactChannels

        val email = channels.single { it.kind == ContactKind.Email }
        assertEquals("mailto:pranithrajamoses@gmail.com", email.url)

        val phones = channels.filter { it.kind == ContactKind.Phone }
        assertEquals(listOf("Saudi Arabia", "India"), phones.map { it.label })
        phones.forEach { phone ->
            assertTrue(Regex("^tel:\\+\\d{8,15}$").matches(phone.url), "Invalid tel link: ${phone.url}")
            val digits = phone.url.removePrefix("tel:+")
            assertEquals(digits, phone.displayValue.filter { it.isDigit() }, "Displayed number must match the tel link")

            val whatsApp = assertNotNull(phone.whatsAppUrl, "Both numbers are confirmed on WhatsApp")
            assertTrue(Regex("^https://wa\\.me/\\d{8,15}$").matches(whatsApp), "Invalid WhatsApp link: $whatsApp")
            assertEquals(digits, whatsApp.removePrefix("https://wa.me/"), "WhatsApp link must use the same number")
        }

        val github = channels.single { it.kind == ContactKind.GitHub }
        assertEquals("https://github.com/pranithrajamoses-dev", github.url)

        val linkedIn = PortfolioData.linkedInUrl
        if (linkedIn != null) {
            assertTrue(linkedIn.startsWith("https://www.linkedin.com/in/"), "LinkedIn URL must be a profile URL")
            assertTrue(channels.any { it.kind == ContactKind.LinkedIn && it.url == linkedIn })
        } else {
            assertTrue(channels.none { it.kind == ContactKind.LinkedIn })
        }
    }

    @Test
    fun portfolioCopyExcludesUnsupportedClaimsAndSensitiveIdentifiers() {
        val allText = allSiteCopy().lowercase()

        val forbiddenPhrases = listOf(
            "predictive maintenance",
            "offline-first",
            "cloud sync",
            "token validation",
            "avc-defense.com",
            "192.168.",
            // Defense customer and equipment designations are generalized on the site.
            "rsaf",
            "royal saudi",
            "bak-14",
            "bak-15",
            "bak 14",
            "bak 15"
        )

        forbiddenPhrases.forEach { phrase ->
            assertFalse(
                allText.contains(phrase),
                "Portfolio copy must not contain '$phrase'"
            )
        }
    }

    private fun allSiteCopy(): String = buildString {
        with(PortfolioData) {
            appendLine(name)
            titleParts.forEach(::appendLine)
            appendLine(intro)
            glance.forEach { appendLine("${it.label} ${it.value} ${it.detail.orEmpty()}") }
            appendLine(aboutTitle)
            aboutParagraphs.forEach(::appendLine)
            focusAreas.forEach(::appendLine)
            skillCategories.forEach { appendLine(it.categoryName); it.skills.forEach(::appendLine) }
            experiences.forEach {
                appendLine("${it.company} ${it.role} ${it.location} ${it.period} ${it.domain}")
                it.bulletPoints.forEach(::appendLine)
                it.technologies.forEach(::appendLine)
            }
            appendLine(projectsIntro)
            projects.forEach {
                appendLine("${it.title} ${it.category} ${it.organization.orEmpty()} ${it.period.orEmpty()} ${it.platform}")
                appendLine(it.summary)
                it.responsibilities.forEach(::appendLine)
                it.highlights.forEach(::appendLine)
                it.techChips.forEach(::appendLine)
            }
            appendLine("${education.degree} ${education.institution} ${education.years} ${education.score}")
            appendLine(resume.description)
            appendLine(contactIntro)
            appendLine(contactLocation)
            contactChannels.forEach { appendLine("${it.label} ${it.displayValue} ${it.url} ${it.whatsAppUrl.orEmpty()}") }
        }
    }
}
