package util

import kotlinx.browser.window

@JsFun("() => { if (typeof window.__hidePortfolioLoader === 'function') { window.__hidePortfolioLoader(); } }")
private external fun hideLoaderJs()

actual fun openUrl(url: String) {
    if (url.startsWith("mailto:", ignoreCase = true)) {
        window.location.href = url
    } else {
        window.open(url, "_blank", "noopener,noreferrer")
    }
}

actual fun onAppFirstFrameReady() {
    hideLoaderJs()
}
