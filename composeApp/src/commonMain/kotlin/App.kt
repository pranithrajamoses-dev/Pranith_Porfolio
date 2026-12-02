import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import components.FocusVisibility
import components.LocalFocusVisibility
import components.MobileMenu
import components.NavBar
import kotlinx.coroutines.launch
import model.PortfolioData
import sections.AboutSection
import sections.ContactSection
import sections.EducationSection
import sections.ExperienceSection
import sections.FooterSection
import sections.HeroSection
import sections.ProjectsSection
import sections.ResumeSection
import sections.SkillsSection
import theme.AppColors
import theme.PortfolioTheme
import theme.WindowSize
import theme.loadInterFontFamily
import util.copyToClipboard
import util.downloadFile
import util.onAppFirstFrameReady
import util.openUrl
import util.prefersReducedMotion
import kotlin.math.roundToInt

private const val HOME_SECTION = "home"
private const val LAST_SECTION = "contact"
private const val SCROLL_DURATION_MS = 450

@Composable
fun App() {
    // The HTML loader stays visible until Inter is ready, so text never renders in a fallback font.
    var fontFamily by remember { mutableStateOf<FontFamily?>(null) }
    LaunchedEffect(Unit) {
        fontFamily = loadInterFontFamily()
    }

    val loadedFontFamily = fontFamily
    if (loadedFontFamily != null) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.Background)
        ) {
            PortfolioTheme(
                fontFamily = loadedFontFamily,
                windowSize = WindowSize.fromWidth(maxWidth)
            ) {
                PortfolioPage()
            }
        }
    }
}

@Composable
private fun PortfolioPage() {
    LaunchedEffect(Unit) {
        onAppFirstFrameReady()
    }

    val windowSize = theme.AppTheme.windowSize
    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    val sectionOffsets = remember { mutableStateMapOf<String, Int>() }
    val focusVisibility = remember { FocusVisibility() }
    val reduceMotion = remember { prefersReducedMotion() }
    var menuOpen by remember { mutableStateOf(false) }

    LaunchedEffect(windowSize) {
        if (windowSize == WindowSize.Expanded) menuOpen = false
    }

    val activationOffsetPx = with(LocalDensity.current) { 120.dp.roundToPx() }
    val activeSection by remember(activationOffsetPx) {
        derivedStateOf { resolveActiveSection(scrollState, sectionOffsets, activationOffsetPx) }
    }

    fun navigateTo(section: String) {
        menuOpen = false
        coroutineScope.launch {
            val target = (sectionOffsets[section] ?: 0).coerceIn(0, scrollState.maxValue)
            if (reduceMotion) {
                scrollState.scrollTo(target)
            } else {
                scrollState.animateScrollTo(target, tween(SCROLL_DURATION_MS, easing = FastOutSlowInEasing))
            }
        }
    }

    fun Modifier.trackSection(id: String): Modifier = onGloballyPositioned { coordinates ->
        sectionOffsets[id] = coordinates.positionInParent().y.roundToInt()
    }

    val resume = PortfolioData.resume

    CompositionLocalProvider(LocalFocusVisibility provides focusVisibility) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .onPreviewKeyEvent { event ->
                    if (event.type == KeyEventType.KeyDown) {
                        if (event.key == Key.Tab) focusVisibility.onKeyboardNavigation()
                        if (event.key == Key.Escape && menuOpen) {
                            menuOpen = false
                            return@onPreviewKeyEvent true
                        }
                    }
                    false
                }
                .pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (true) {
                            val event = awaitPointerEvent(PointerEventPass.Initial)
                            if (event.type == PointerEventType.Press) focusVisibility.onPointerPress()
                        }
                    }
                }
        ) {
            NavBar(
                activeSection = activeSection,
                menuOpen = menuOpen,
                onToggleMenu = { menuOpen = !menuOpen },
                onNavigate = ::navigateTo
            )

            Box(Modifier.fillMaxWidth().weight(1f)) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                ) {
                    HeroSection(
                        onViewProjects = { navigateTo("projects") },
                        onDownloadResume = { downloadFile(resume.path, resume.fileName) },
                        onContact = { navigateTo(LAST_SECTION) },
                        modifier = Modifier.trackSection(HOME_SECTION)
                    )
                    AboutSection(Modifier.trackSection("about"))
                    SkillsSection(Modifier.trackSection("skills"))
                    ExperienceSection(Modifier.trackSection("experience"))
                    ProjectsSection(Modifier.trackSection("projects"))
                    EducationSection(Modifier.trackSection("education"))
                    ResumeSection(
                        onDownloadResume = { downloadFile(resume.path, resume.fileName) },
                        onOpenResume = { openUrl(resume.path) },
                        modifier = Modifier.trackSection("resume")
                    )
                    ContactSection(
                        onOpenUrl = ::openUrl,
                        onCopy = ::copyToClipboard,
                        modifier = Modifier.trackSection(LAST_SECTION)
                    )
                    FooterSection(onOpenUrl = ::openUrl)
                }

                if (menuOpen && windowSize != WindowSize.Expanded) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(AppColors.Scrim)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClickLabel = "Close navigation menu"
                            ) { menuOpen = false }
                    )
                    MobileMenu(activeSection = activeSection, onNavigate = ::navigateTo)
                }
            }
        }
    }
}

/**
 * The active nav item is the last section whose top has scrolled to within
 * [activationOffsetPx] of the navbar. At the very bottom of the page, Contact wins.
 */
private fun resolveActiveSection(
    scrollState: ScrollState,
    sectionOffsets: SnapshotStateMap<String, Int>,
    activationOffsetPx: Int
): String {
    val scroll = scrollState.value
    if (scrollState.maxValue > 0 && scroll >= scrollState.maxValue - 2) return LAST_SECTION
    return PortfolioData.navItems
        .map { it.targetSection }
        .lastOrNull { section -> (sectionOffsets[section] ?: Int.MAX_VALUE) <= scroll + activationOffsetPx }
        ?: HOME_SECTION
}
