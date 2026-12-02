package components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

/**
 * Minimal 24 × 24 stroke icons (1.8 px, round caps), drawn from SVG path data.
 * No icon library and no emoji; `Icon(tint = …)` recolours them.
 */
object AppIcons {
    val Pin by lazy {
        strokeIcon(
            "Pin",
            "M12 21s-7-6.2-7-11.5A7 7 0 0 1 19 9.5C19 14.8 12 21 12 21z",
            "M9.5 9.5a2.5 2.5 0 1 0 5 0a2.5 2.5 0 1 0 -5 0z"
        )
    }
    val Download by lazy { strokeIcon("Download", "M12 4v11", "M7 10l5 5 5-5", "M5 20h14") }
    val ArrowRight by lazy { strokeIcon("ArrowRight", "M5 12h14", "M13 6l6 6-6 6") }
    val Menu by lazy { strokeIcon("Menu", "M4 7h16", "M4 12h16", "M4 17h16") }
    val Close by lazy { strokeIcon("Close", "M6 6l12 12", "M18 6L6 18") }
    val Mail by lazy {
        strokeIcon(
            "Mail",
            "M5 5h14a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2H5a2 2 0 0 1 -2 -2V7a2 2 0 0 1 2 -2z",
            "M3 7l9 6 9-6"
        )
    }
    val Phone by lazy {
        strokeIcon(
            "Phone",
            "M5 4h4l2 5-2.5 1.5a11 11 0 0 0 5 5L15 13l5 2v4a2 2 0 0 1 -2 2A16 16 0 0 1 3 6a2 2 0 0 1 2 -2z"
        )
    }
    val Chat by lazy {
        strokeIcon("Chat", "M21 12a8.5 8.5 0 0 1 -12.6 7.4L3 21l1.6-5.2A8.5 8.5 0 1 1 21 12z")
    }
    val Code by lazy { strokeIcon("Code", "M8 8l-4 4 4 4", "M16 8l4 4-4 4") }
    val ExternalLink by lazy {
        strokeIcon(
            "ExternalLink",
            "M14 4h6v6",
            "M20 4l-9 9",
            "M18 14v5a1 1 0 0 1 -1 1H5a1 1 0 0 1 -1 -1V7a1 1 0 0 1 1 -1h5"
        )
    }
    val Copy by lazy {
        strokeIcon(
            "Copy",
            "M11 9h7a2 2 0 0 1 2 2v7a2 2 0 0 1 -2 2h-7a2 2 0 0 1 -2 -2v-7a2 2 0 0 1 2 -2z",
            "M5 15V5a1 1 0 0 1 1 -1h10"
        )
    }
    val Check by lazy { strokeIcon("Check", "M5 12.5l4.5 4.5L19 7.5") }
    val File by lazy {
        strokeIcon(
            "File",
            "M14 3H7a2 2 0 0 0 -2 2v14a2 2 0 0 0 2 2h10a2 2 0 0 0 2 -2V8z",
            "M14 3v5h5"
        )
    }
    val GraduationCap by lazy { strokeIcon("GraduationCap", "M2 9l10-5 10 5-10 5z", "M6 11v5c3 2 9 2 12 0v-5") }
    val Profile by lazy {
        strokeIcon(
            "Profile",
            "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2H5a2 2 0 0 1 -2 -2V5a2 2 0 0 1 2 -2z",
            "M8 10.5V17",
            "M8 7.5v0.01",
            "M12 17v-6.5",
            "M12 13.5a2.5 2.5 0 0 1 5 0V17"
        )
    }

    private fun strokeIcon(name: String, vararg paths: String): ImageVector =
        ImageVector.Builder(
            name = name,
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            paths.forEach { data ->
                addPath(
                    pathData = addPathNodes(data),
                    fill = null,
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 1.8f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                )
            }
        }.build()
}
