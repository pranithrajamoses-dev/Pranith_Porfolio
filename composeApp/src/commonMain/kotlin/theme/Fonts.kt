package theme

import androidx.compose.ui.text.font.FontFamily

/**
 * Loads the bundled Inter weights (Latin subset, SIL OFL 1.1, see
 * composeResources/files/licenses/Inter-OFL.txt). Returns a sans-serif fallback
 * if the files cannot be loaded.
 */
expect suspend fun loadInterFontFamily(): FontFamily
