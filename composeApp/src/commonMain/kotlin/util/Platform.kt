package util

/** Opens a URL. `mailto:` and `tel:` stay in the current tab; web links open in a new tab. */
expect fun openUrl(url: String)

/** Downloads a same-origin file (for example the resume PDF) instead of opening it. */
expect fun downloadFile(path: String, fileName: String)

/** Copies plain text to the system clipboard. */
expect fun copyToClipboard(text: String)

/** The current year from the browser clock. */
expect fun currentYear(): Int

/** True when the visitor's system asks for reduced motion. */
expect fun prefersReducedMotion(): Boolean

/** Hides the HTML loading screen once the first Compose frame is ready. */
expect fun onAppFirstFrameReady()
