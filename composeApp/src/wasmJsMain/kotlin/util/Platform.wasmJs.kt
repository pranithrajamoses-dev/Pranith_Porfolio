package util

import kotlinx.browser.window

@JsFun("() => { if (typeof window.__hidePortfolioLoader === 'function') { window.__hidePortfolioLoader(); } }")
private external fun hideLoaderJs()

@JsFun(
    """(path, name) => {
        const link = document.createElement('a');
        link.href = path;
        link.download = name;
        link.rel = 'noopener';
        link.style.display = 'none';
        document.body.appendChild(link);
        link.click();
        link.remove();
    }"""
)
private external fun downloadFileJs(path: String, name: String)

@JsFun(
    """(text) => {
        const fallback = () => {
            const area = document.createElement('textarea');
            area.value = text;
            area.setAttribute('readonly', '');
            area.style.position = 'fixed';
            area.style.opacity = '0';
            document.body.appendChild(area);
            area.select();
            try { document.execCommand('copy'); } catch (e) {}
            area.remove();
        };
        if (navigator.clipboard && window.isSecureContext) {
            navigator.clipboard.writeText(text).catch(fallback);
        } else {
            fallback();
        }
    }"""
)
private external fun copyToClipboardJs(text: String)

@JsFun("() => new Date().getFullYear()")
private external fun currentYearJs(): Int

@JsFun("() => !!(window.matchMedia && window.matchMedia('(prefers-reduced-motion: reduce)').matches)")
private external fun prefersReducedMotionJs(): Boolean

actual fun openUrl(url: String) {
    val opensInPlace = url.startsWith("mailto:", ignoreCase = true) ||
        url.startsWith("tel:", ignoreCase = true)
    if (opensInPlace) {
        window.location.href = url
    } else {
        window.open(url, "_blank", "noopener,noreferrer")
    }
}

actual fun downloadFile(path: String, fileName: String) {
    downloadFileJs(path, fileName)
}

actual fun copyToClipboard(text: String) {
    copyToClipboardJs(text)
}

actual fun currentYear(): Int = currentYearJs()

actual fun prefersReducedMotion(): Boolean = prefersReducedMotionJs()

actual fun onAppFirstFrameReady() {
    hideLoaderJs()
}
