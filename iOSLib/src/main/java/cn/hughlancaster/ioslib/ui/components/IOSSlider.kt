package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

@Composable
fun IOSSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isDarkTheme: Boolean = false
) {
    var isPressed by remember { mutableStateOf(false) }

    
    val thumbSize by animateDpAsState(
        targetValue = if (isPressed) 32.dp else 28.dp,
        animationSpec = IOSPhysics.interactiveSpring(),
        label = "ThumbSize"
    )
    val thumbElevation by animateDpAsState(
        targetValue = if (isPressed) 6.dp else 3.dp,
        animationSpec = IOSPhysics.interactiveSpring(),
        label = "ThumbElevation"
    )

    
    val activeTrackColor = if (enabled) Color(0xFF0A7AFF) else Color(0x800A7AFF)
    val inactiveTrackColor = if (isDarkTheme) Color(0x33FFFFFF) else Color(0x1A000000)

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp) 
            .pointerInput(enabled) {
                if (!enabled) return@pointerInput
                
                awaitEachGesture {
                    val downEvent = awaitFirstDown()
                    isPressed = true

                    val maxWidthPx = size.width.toFloat()
                    val range = valueRange.endInclusive - valueRange.start

                    
                    var currentX = downEvent.position.x.coerceIn(0f, maxWidthPx)
                    var fraction = currentX / maxWidthPx
                    onValueChange(valueRange.start + fraction * range)

                    var pointerEvent = downEvent
                    while (pointerEvent.pressed) {
                        pointerEvent.consume()
                        val event = awaitPointerEvent()
                        val change = event.changes.firstOrNull()
                        if (change != null && change.pressed) {
                            pointerEvent = change
                            currentX = change.position.x.coerceIn(0f, maxWidthPx)
                            fraction = currentX / maxWidthPx
                            onValueChange(valueRange.start + fraction * range)
                        } else {
                            break
                        }
                    }
                    isPressed = false
                }
            },
        contentAlignment = Alignment.CenterStart
    ) {
        
        val fraction = ((value - valueRange.start) / (valueRange.endInclusive - valueRange.start)).coerceIn(0f, 1f)

        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(CircleShape)
                .background(inactiveTrackColor)
        )

        
        Box(
            modifier = Modifier
                .fillMaxWidth(fraction = fraction)
                .height(4.dp)
                .clip(CircleShape)
                .background(activeTrackColor)
        )

        
        Box(
            modifier = Modifier
                
                .offset(x = (maxWidth - 28.dp) * fraction - (thumbSize - 28.dp) / 2)
                .size(thumbSize)
                .shadow(elevation = thumbElevation, shape = CircleShape, spotColor = Color.Black.copy(alpha = 0.3f))
                .background(Color.White, CircleShape)
        )
    }
}