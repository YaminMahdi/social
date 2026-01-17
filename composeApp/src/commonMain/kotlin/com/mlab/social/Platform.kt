package com.mlab.social

import androidx.compose.ui.platform.ClipEntry

@Suppress("EnumEntryName")
enum class Platform(var info: String = "") {
    Android,
    iOS
}

expect fun getPlatform(): Platform

expect suspend fun ClipEntry.getText() : String?
