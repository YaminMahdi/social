package com.mlab.social.presentation.screens.auth

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardIos
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFontFamilyResolver
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.mlab.social.ui.theme.Dimen
import com.mlab.social.ui.theme.SocialTheme
import com.mlab.social.ui.theme.getAlphabetLightColor
import com.mlab.social.utils.bounceOnClick
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.mlab.social.ui.theme.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun OnboardingScreen(
    onNextClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val infiniteTransition = rememberInfiniteTransition(label = "floating_animation")

    val floatingOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "floating_offset"
    )

    Column(
        modifier = modifier
            .padding(Dimen.StandardPlus),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        
        // Floating service tags illustration
        Box(
            modifier = Modifier
                .size(380.dp)
                .padding(Dimen.StandardPlus),
            contentAlignment = Alignment.Center
        ) {
            // Central oval shape
            Box(
                modifier = Modifier.padding(Dimen.StandardPlus)
                    .width(200.dp)
                    .height(300.dp)
                    .background(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(.5f),
                        shape = RoundedCornerShape(100.dp)
                    )
            )

            // Floating service tags
            FloatingServiceTags(
                rotation = floatingOffset,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(Dimen.Large))

        // Title
        Text(
            text = "Plumber & expert\nnearby you",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = Dimen.Large.sp
            ),
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = Dimen.Standard)
        )

        Spacer(modifier = Modifier.height(Dimen.Standard))

        // Description
        Text(
            text = "Lorem ipsum is a placeholder text commonly\nused to demonstrate the visual.",
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = Dimen.Standard.sp
            ),
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            modifier = Modifier.padding(horizontal = Dimen.Standard)
        )

        Spacer(modifier = Modifier.height(Dimen.Large))

        // Next button
        IconButton(
            onClick = onNextClick,
            modifier = Modifier.size(Dimen.ExtraLarge)
                .bounceOnClick(),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForwardIos,
                contentDescription = "Next",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(Dimen.Large)
            )
        }

    }
}

@Composable
private fun FloatingServiceTags(
    rotation: Float,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    val ffr = LocalFontFamilyResolver.current

    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2, size.height / 2)
        val radius = size.minDimension / 3

        // Service tags data
        val services = listOf(
            ServiceTag("Makeup", 0f),
            ServiceTag("Plumbing", 45f),
            ServiceTag("AC Repair", 90f),
            ServiceTag("Cleaning", 135f),
            ServiceTag("Install", 180f),
            ServiceTag("Beauty", 225f),
            ServiceTag("Painting", 270f)
        )

        services.forEach { service ->
            val angle = (service.baseAngle + rotation).toDouble() / 180.0 * PI
            val x = center.x + radius * cos(angle).toFloat()
            val y = center.y + radius * sin(angle).toFloat()

            val textLayoutResult = TextMeasurer(
                defaultFontFamilyResolver = ffr,
                defaultDensity = this as Density,
                defaultLayoutDirection = LayoutDirection.Ltr
            ).measure(
                text = AnnotatedString(service.name),
                style = TextStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )
            )
            drawServiceTag(
                textLayoutResult = textLayoutResult,
                center = Offset(x, y),
                color = service.name.getAlphabetLightColor(),
                density = density
            )
        }
    }
}

private fun DrawScope.drawServiceTag(
    textLayoutResult: TextLayoutResult,
    center: Offset,
    color: Color,
    density: Density,
) {
    val paddingHorizontal = with(density) { 12.dp.toPx() }
    val paddingVertical = with(density) { 6.dp.toPx() }

    // Approximate text width (this is a simplified calculation)
    val textWidth = textLayoutResult.size.width.toFloat()
    val textHeight = textLayoutResult.size.height.toFloat()
    val tagWidth = textWidth + paddingHorizontal * 2
    val tagHeight = textHeight + paddingVertical * 2

    // Draw rounded rectangle background
    drawRoundRect(
        color = color,
        topLeft = Offset(
            center.x - tagWidth / 2,
            center.y - tagHeight / 2
        ),
        size = Size(tagWidth, tagHeight),
        cornerRadius = CornerRadius(tagHeight / 2)
    )
    // Draw text using native canvas
    drawText(
        textLayoutResult = textLayoutResult,
        topLeft = Offset(
            center.x - textWidth / 2,
            center.y - textHeight / 2
        ),
        color = Color.White
    )
}

private data class ServiceTag(
    val name: String,
    val baseAngle: Float,
)

@Preview(showBackground = true)
@Composable
private fun OnboardingScreenPreview() {
    SocialTheme {
        OnboardingScreen(modifier = Modifier.fillMaxSize().background(Color.White))
    }
}