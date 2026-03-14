package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring 
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip 
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
@Composable
fun IOSSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isDarkTheme: Boolean = false
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState() 

    val trackColor by animateColorAsState(
        targetValue = when {
            !enabled -> if (isDarkTheme) Color(0x33FFFFFF) else Color(0x1A000000)
            checked -> Color(0xFF34C759)
            else -> if (isDarkTheme) Color(0x4DFFFFFF) else Color(0x26000000)
        }, animationSpec = IOSPhysics.colorSpring, label = "TrackColor"
    )

    val thumbOffset by animateDpAsState(
        targetValue = if (checked) 21.dp else 2.dp,
        animationSpec = IOSPhysics.interactiveSpring(), label = "ThumbOffset"
    )
    val thumbWidth by animateDpAsState(
        targetValue = if (isPressed) 33.dp else 27.dp,
        animationSpec = IOSPhysics.interactiveSpring(), label = "ThumbWidth"
    )
    val actualOffset = if (checked && isPressed) thumbOffset - 6.dp else thumbOffset

    Box(
        modifier = modifier
            .width(51.dp)
            .height(31.dp)
            .clip(RoundedCornerShape(15.5.dp))
            .background(trackColor)
            
            .clickable(
                interactionSource = interactionSource,
                indication = null, 
                enabled = enabled,
                onClick = { onCheckedChange(!checked) }
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .offset(x = actualOffset)
                .size(width = thumbWidth, height = 27.dp)
                .shadow(elevation = if (isPressed) 2.dp else 4.dp, shape = CircleShape, spotColor = Color.Black.copy(alpha = 0.2f))
                .background(Color.White, CircleShape)
        )
    }
}