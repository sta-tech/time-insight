package io.timeinsight.app

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "time-insight-app",
    ) {
        App()
    }
}