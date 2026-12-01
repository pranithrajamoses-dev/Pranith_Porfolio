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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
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
import util.onAppFirstFrameReady
import util.openUrl
import kotlin.math.roundToInt

@Composable
fun App() {
    LaunchedEffect(Unit) {
        onAppFirstFrameReady()
    }

    PortfolioTheme {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(BgBase)
        ) {
            val isCompact = maxWidth < 768.dp
            val scrollState = rememberScrollState()
            val coroutineScope = rememberCoroutineScope()
            val sectionOffsets = remember { mutableStateMapOf<String, Int>() }

            fun scrollTo(section: String) {
                coroutineScope.launch {
                    val target = when (section) {
                        "hero", "about" -> 0
                        else -> sectionOffsets[section] ?: 0
                    }
                    scrollState.animateScrollTo(target)
                }
            }

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Fixed/Sticky Top Navigation
                Navbar(
                    onNavigateToSection = ::scrollTo,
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
                            onNavigateToSection = ::scrollTo,
                            onDownloadResume = {
                                openUrl("./Pranith-Android-Engineer-Resume.pdf")
                            },
                            modifier = Modifier.onGloballyPositioned {
                                sectionOffsets["hero"] = it.positionInParent().y.roundToInt()
                                sectionOffsets["about"] = it.positionInParent().y.roundToInt()
                            },
                            isCompact = isCompact
                        )

                        SkillsSection(
                            modifier = Modifier.onGloballyPositioned {
                                sectionOffsets["skills"] = it.positionInParent().y.roundToInt()
                            },
                            isCompact = isCompact
                        )

                        ExperienceSection(
                            modifier = Modifier.onGloballyPositioned {
                                sectionOffsets["experience"] = it.positionInParent().y.roundToInt()
                            },
                            isCompact = isCompact
                        )

                        ProjectsSection(
                            modifier = Modifier.onGloballyPositioned {
                                sectionOffsets["projects"] = it.positionInParent().y.roundToInt()
                            },
                            isCompact = isCompact
                        )

                        ResumeContactSection(
                            onDownloadResume = {
                                openUrl("./Pranith-Android-Engineer-Resume.pdf")
                            },
                            onOpenUrl = { url ->
                                openUrl(url)
                            },
                            onResumePositioned = { mod ->
                                mod.onGloballyPositioned {
                                    sectionOffsets["resume"] = it.positionInParent().y.roundToInt()
                                }
                            },
                            onContactPositioned = { mod ->
                                mod.onGloballyPositioned {
                                    sectionOffsets["contact"] = it.positionInParent().y.roundToInt()
                                }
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
