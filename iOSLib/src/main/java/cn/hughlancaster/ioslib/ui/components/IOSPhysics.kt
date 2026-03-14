package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring


object IOSPhysics {
    
    fun <T> interactiveSpring() = spring<T>(
        dampingRatio = 0.7f,
        stiffness = 400f
    )

    
    fun <T> modalSpring() = spring<T>(
        dampingRatio = 0.65f,
        stiffness = 300f
    )

    
    val colorSpring = spring<androidx.compose.ui.graphics.Color>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessLow
    )
}