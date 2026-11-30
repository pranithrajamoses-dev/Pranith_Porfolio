import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.CanvasBasedWindow

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    CanvasBasedWindow(
        title = "Pranith Raja Moses | Android Software Engineer & Systems Architect",
        canvasElementId = "ComposeTarget"
    ) {
        App()
    }
}
