package com.mlab.social

import android.os.Build
import androidx.compose.ui.platform.ClipEntry
import com.mlab.social.utils.tryGet

actual fun getPlatform(): Platform= Platform.Android.apply {
    info = "Android ${Build.VERSION.SDK_INT}"
}

actual suspend fun ClipEntry.getText(): String? {
    return tryGet {
        val itemCount = clipData.itemCount
        var textFull = ""
        for (i in 0 ..< itemCount) {
            val item = clipData.getItemAt(i)
            val text = item?.text
            if (text != null)
                textFull += text
        }
        textFull.ifEmpty { null }
    }
}