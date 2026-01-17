package com.mlab.social.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.mlab.social.utils.roundBy
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun IconDualTinted(
    imageVector: ImageVector,
    modifier: Modifier = Modifier.size(24.dp),
    baseTint: Color = MaterialTheme.colorScheme.outlineVariant,
    overlayTint: Color = MaterialTheme.colorScheme.primary, //Color(0xffffa825),
    clipPercent: Float = 0.5f,
    clipHorizontally: Boolean = true,
) {
    Box(modifier = modifier) {
        // Full icon with base tint
        Icon(
            imageVector = imageVector,
            contentDescription = null,
            tint = baseTint,
            modifier = Modifier.fillMaxSize()
        )

        // Left overlay with different tint
        Icon(
            imageVector = imageVector,
            contentDescription = null,
            tint = overlayTint,
            modifier = Modifier
                .fillMaxSize()
                .drawWithContent {
                    clipRect(
                        left = 0f,
                        top = 0f,
                        right = if (clipHorizontally) size.width * clipPercent.roundBy(.5) else size.width,
                        bottom = if (clipHorizontally) size.height else size.height * clipPercent.roundBy(.5),
                    ) {
                        this@drawWithContent.drawContent()
                    }
                }
        )
    }
}


//fun Number.roundBy(step: Double = 0.25): Float {
//    return (round(toDouble() / step) * step).coerceIn(0.0, 1.0).toFloat()
//}


@Preview
@Composable
private fun IconDualTintedPre() {
    IconDualTinted(Icons.Rounded.Star)
}
