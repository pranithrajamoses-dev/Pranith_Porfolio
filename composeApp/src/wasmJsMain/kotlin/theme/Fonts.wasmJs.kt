package theme

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.Font
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withTimeoutOrNull
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getFontResourceBytes
import org.jetbrains.compose.resources.getSystemResourceEnvironment
import portfolio.generated.resources.Res
import portfolio.generated.resources.inter_bold
import portfolio.generated.resources.inter_medium
import portfolio.generated.resources.inter_regular
import portfolio.generated.resources.inter_semibold

private const val FONT_LOAD_TIMEOUT_MS = 6_000L

/**
 * Loads the bundled Inter weights (Latin subset, SIL OFL 1.1) before the first frame,
 * so text never flashes in a fallback font. Falls back to the platform sans-serif
 * family if the files cannot be fetched in time.
 */
@OptIn(ExperimentalResourceApi::class)
actual suspend fun loadInterFontFamily(): FontFamily {
    val loaded = withTimeoutOrNull(FONT_LOAD_TIMEOUT_MS) {
        runCatching {
            val environment = getSystemResourceEnvironment()
            val weights = listOf(
                Res.font.inter_regular to FontWeight.Normal,
                Res.font.inter_medium to FontWeight.Medium,
                Res.font.inter_semibold to FontWeight.SemiBold,
                Res.font.inter_bold to FontWeight.Bold
            )
            coroutineScope {
                weights.map { (resource, weight) ->
                    async {
                        Font(
                            identity = "Inter-${weight.weight}",
                            data = getFontResourceBytes(environment, resource),
                            weight = weight
                        )
                    }
                }.awaitAll()
            }
        }.getOrNull()
    }
    return if (loaded != null) FontFamily(loaded) else FontFamily.SansSerif
}
