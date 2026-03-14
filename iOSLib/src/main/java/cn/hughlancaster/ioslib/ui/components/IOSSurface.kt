package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.hazeEffect


@Composable
fun IOSSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    backgroundColor: Color = Color.White,
    useLiquidGlass: Boolean = false,
    hazeState: HazeState? = null,
    isDarkTheme: Boolean = false,
    elevation: Dp = 0.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && onClick != null) 0.96f else 1f,
        label = "surfaceScale"
    )

    val animatedElevation by animateFloatAsState(
        targetValue = if (isPressed && onClick != null) (elevation.value * 0.5f) else elevation.value,
        label = "surfaceElevation"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = animatedElevation.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.05f),
                spotColor = Color.Black.copy(alpha = 0.1f)
            )
            .then(
                if (useLiquidGlass) {
                    Modifier
                        .clip(shape)
                        .then(
                            if (hazeState != null) {
                                Modifier.hazeEffect(
                                    state = hazeState,
                                    style = HazeStyle(
                                        blurRadius = 30.dp,
                                        noiseFactor = 0.05f,
                                        tint = null 
                                    )
                                )
                            } else Modifier
                        )
                        .liquidGlassOptics(shape = shape, isDarkTheme = isDarkTheme)
                } else {
                    Modifier
                        .background(color = backgroundColor, shape = shape)
                        .clip(shape)
                }
            )
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onClick
                    )
                } else Modifier
            ),
        content = content
    )
}


private fun Modifier.liquidGlassOptics(
    shape: Shape,
    isDarkTheme: Boolean
): Modifier = this.drawWithCache {
    val outline = shape.createOutline(size, layoutDirection, this)

    
    val fillBrush = Brush.linearGradient(
        colors = if (isDarkTheme) {
            listOf(Color(0x4DFFFFFF), Color(0x0AFFFFFF), Color(0x1AFFFFFF))
        } else {
            listOf(Color(0x80FFFFFF), Color(0x1AFFFFFF), Color(0x4DFFFFFF))
        },
        start = Offset.Zero,
        end = Offset(size.width, size.height)
    )

    
    val refractionBrush = Brush.linearGradient(
        colors = if (isDarkTheme) {
            listOf(Color(0x99FFFFFF), Color.Transparent, Color.Transparent, Color(0x80000000))
        } else {
            listOf(Color(0xCCFFFFFF), Color.Transparent, Color.Transparent, Color(0x4D000000))
        },
        start = Offset.Zero,
        end = Offset(size.width, size.height)
    )

    
    val specularBrush = Brush.linearGradient(
        colors = if (isDarkTheme) {
            listOf(Color(0xFFFFFFFF), Color(0x33FFFFFF), Color(0x4D000000))
        } else {
            listOf(Color(0xFFFFFFFF), Color(0x4DFFFFFF), Color(0x1A000000))
        },
        start = Offset.Zero,
        end = Offset(size.width, size.height)
    )

    onDrawWithContent {
        drawContent() 

        
        drawOutline(outline, fillBrush)

        
        drawOutline(
            outline = outline,
            brush = refractionBrush,
            style = Stroke(width = 1.dp.toPx())
        )

        
        drawOutline(
            outline = outline,
            brush = specularBrush,
            style = Stroke(width = 1f)
        )
    }
}