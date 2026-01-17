package com.mlab.social

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.platform.ClipEntry
import platform.UIKit.UIDevice

actual fun getPlatform(): Platform = Platform.iOS.apply {
    info = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

@OptIn(ExperimentalComposeUiApi::class)
actual suspend fun ClipEntry.getText() = getPlainText()