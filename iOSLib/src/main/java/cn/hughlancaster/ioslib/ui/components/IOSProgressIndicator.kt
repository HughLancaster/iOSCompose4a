package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt




@Composable
fun IOSActivityIndicator(
    modifier: Modifier = Modifier,
    color: Color = Color.Gray,
    strokeWidth: Float = 6f
) {
    
    val infiniteTransition = rememberInfiniteTransition(label = "indicatorTransition")

    
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "indicatorAngle"
    )

    
    val tickRotation = (angle / 45f).roundToInt() * 45f

    Canvas(modifier = modifier.size(24.dp)) {
        val radius = size.width / 2
        val lineLength = radius * 0.45f 
        val innerRadius = radius * 0.45f 

        
        rotate(degrees = tickRotation) {
            
            for (i in 0 until 8) {
                
                val alpha = 1f - (i * 0.1f)
                rotate(degrees = i * 45f) {
                    drawLine(
                        color = color.copy(alpha = alpha.coerceIn(0.1f, 1f)),
                        start = Offset(radius, radius - innerRadius),
                        end = Offset(radius, radius - innerRadius - lineLength),
                        strokeWidth = strokeWidth,
                        cap = StrokeCap.Round 
                    )
                }
            }
        }
    }
}


@Composable
fun IOSCircularProgressIndicator(
    progress: Float, 
    modifier: Modifier = Modifier,
    activeColor: Color = Color(0xFF007AFF), 
    trackColor: Color = Color(0xFFE5E5EA), 
    strokeWidth: Float = 12f
) {
    
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = IOSPhysics.interactiveSpring(), 
        label = "animatedProgress"
    )

    Canvas(modifier = modifier.size(40.dp)) {
        
        drawArc(
            color = trackColor,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
            size = Size(size.width, size.height)
        )

        
        drawArc(
            color = activeColor,
            startAngle = -90f, 
            sweepAngle = animatedProgress * 360f,
            useCenter = false,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
            size = Size(size.width, size.height)
        )
    }
}