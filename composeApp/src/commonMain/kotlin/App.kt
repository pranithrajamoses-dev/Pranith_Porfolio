import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.Navbar
import kotlinx.coroutines.launch
import sections.ExperienceSection
import sections.FooterSection
import sections.HeroSection
import sections.ProjectsSection
import sections.ResumeContactSection
import sections.SkillsSection
import theme.BgBase
import theme.PortfolioTheme
import theme.Spacing
import util.openUrl

@Composable
fun App() {
    PortfolioTheme {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(BgBase)
        ) {
            val isCompact = maxWidth < 768.dp
            val scrollState = rememberScrollState()
            val coroutineScope = rememberCoroutineScope()

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Fixed/Sticky Top Navigation
                Navbar(
                    onNavigateToSection = { section ->
                        coroutineScope.launch {
                            val targetOffset = when (section) {
                                "hero", "about" -> 0
                                "skills" -> 700
                                "experience" -> 1500
                                "projects" -> 2400
                                "resume" -> 3500
                                "contact" -> 4000
                                else -> 0
                            }
                            scrollState.animateScrollTo(targetOffset)
                        }
                    },
                    isCompact = isCompact
                )

                // Main Scrollable Content Container
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(scrollState),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 1140.dp)
                            .padding(horizontal = if (isCompact) Spacing.md else Spacing.lg),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        HeroSection(
                            onNavigateToSection = { section ->
                                coroutineScope.launch {
                                    val targetOffset = when (section) {
                                        "projects" -> 2400
                                        "contact" -> 4000
                                        else -> 0
                                    }
                                    scrollState.animateScrollTo(targetOffset)
                                }
                            },
                            onDownloadResume = {
                                openUrl("./Pranith-Android-Engineer-Resume.pdf")
                            },
                            isCompact = isCompact
                        )

                        SkillsSection(
                            isCompact = isCompact
                        )

                        ExperienceSection(
                            isCompact = isCompact
                        )

                        ProjectsSection(
                            isCompact = isCompact
                        )

                        ResumeContactSection(
                            onDownloadResume = {
                                openUrl("./Pranith-Android-Engineer-Resume.pdf")
                            },
                            onOpenUrl = { url ->
                                openUrl(url)
                            },
                            isCompact = isCompact
                        )

                        FooterSection()
                    }
                }
            }
        }
    }
}
