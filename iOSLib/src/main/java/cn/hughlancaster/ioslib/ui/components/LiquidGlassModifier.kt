package cn.hughlancaster.ioslib.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


fun Modifier.liquidGlass(
    shape: Shape = RoundedCornerShape(16.dp),
    enabled: Boolean = true,
    isDarkTheme: Boolean = false,
    elevation: Dp = 8.dp 
): Modifier {
    if (!enabled) return this

    
    
    
    val glassFillBrush = Brush.linearGradient(
        colors = if (isDarkTheme) {
            listOf(
                Color(0x4D000000), 
                Color(0x33000000), 
                Color(0x4D000000)  
            )
        } else {
            listOf(
                Color(0xB3FFFFFF), 
                Color(0x80FFFFFF), 
                Color(0x99FFFFFF)  
            )
        }
    )

    
    
    val specularBorderBrush = Brush.linearGradient(
        colors = if (isDarkTheme) {
            listOf(
                Color(0x80FFFFFF), 
                Color(0x1AFFFFFF), 
                Color(0x00FFFFFF), 
                Color(0x4D000000)  
            )
        } else {
            listOf(
                Color(0xFFFFFFFF), 
                Color(0x80FFFFFF), 
                Color(0x00FFFFFF), 
                Color(0x1A000000)  
            )
        }
    )

    return this
        .graphicsLayer {
            this.shape = shape
            clip = true
            
            shadowElevation = elevation.toPx()
            ambientShadowColor = Color.Black.copy(alpha = 0.04f)
            spotShadowColor = Color.Black.copy(alpha = 0.08f)
        }
        .background(brush = glassFillBrush)
        .border(
            width = 0.5.dp, 
            brush = specularBorderBrush,
            shape = shape
        )
}