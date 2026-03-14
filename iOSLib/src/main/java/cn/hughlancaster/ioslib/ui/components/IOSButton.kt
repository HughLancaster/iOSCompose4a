package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp


@Composable
fun IOSButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    backgroundColor: Color = Color(0xFF007AFF), 
    disabledBackgroundColor: Color = Color(0xFFE5E5EA), 
    shape: Shape = CircleShape, 
    useLiquidGlass: Boolean = false, 
    content: @Composable RowScope.() -> Unit
) {
    
    val animatedColor by animateColorAsState(
        targetValue = if (enabled) backgroundColor else disabledBackgroundColor,
        animationSpec = IOSPhysics.colorSpring,
        label = "buttonColor"
    )

    
    IOSSurface(
        modifier = modifier.defaultMinSize(minWidth = 64.dp, minHeight = 44.dp), 
        shape = shape,
        backgroundColor = animatedColor,
        useLiquidGlass = useLiquidGlass,
        elevation = 0.dp, 
        onClick = if (enabled) onClick else null 
    ) {
        
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            content = content
        )
    }
}