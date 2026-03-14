package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun IOSList(
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    val cornerShape = RoundedCornerShape(12.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .liquidGlass(shape = cornerShape, isDarkTheme = isDarkTheme)
            .clip(cornerShape),
        content = content
    )
}

@Composable
fun IOSListItem(
    title: String,
    subtitle: String? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingContent: @Composable (() -> Unit)? = null, 
    showDivider: Boolean = true,
    isDarkTheme: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    
    val highlightColor = if (isPressed && onClick != null) {
        if (isDarkTheme) Color.White.copy(alpha = 0.15f) else Color.Black.copy(alpha = 0.08f)
    } else {
        Color.Transparent
    }

    
    val scale by animateFloatAsState(
        targetValue = if (isPressed && onClick != null) 0.98f else 1f,
        animationSpec = IOSPhysics.interactiveSpring(), label = "ItemScale"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(highlightColor)
            .clickable(
                enabled = onClick != null,
                interactionSource = interactionSource,
                indication = null,
                onClick = { onClick?.invoke() }
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            
            if (leadingIcon != null) {
                Box(modifier = Modifier.padding(end = 16.dp)) {
                    leadingIcon()
                }
            }

            
            Column(modifier = Modifier.weight(1f)) {
                BasicText(
                    text = title,
                    style = TextStyle(
                        color = if (isDarkTheme) Color.White else Color.Black,
                        fontSize = 17.sp
                    )
                )
                if (subtitle != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    BasicText(
                        text = subtitle,
                        style = TextStyle(
                            color = if (isDarkTheme) Color(0x99FFFFFF) else Color(0x99000000),
                            fontSize = 13.sp
                        )
                    )
                }
            }

            
            if (trailingContent != null) {
                Box(modifier = Modifier.padding(start = 16.dp)) {
                    trailingContent()
                }
            } else if (onClick != null) {
                
                Icon(
                    imageVector = Icons.Default.KeyboardArrowRight,
                    contentDescription = null,
                    tint = Color(0x4D3C3C43),
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        
        if (showDivider) {
            val startPadding = if (leadingIcon != null) 16.dp + 24.dp + 16.dp else 16.dp
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = startPadding)
                    .height(0.5.dp)
                    .background(if (isDarkTheme) Color(0x33FFFFFF) else Color(0x26000000))
            )
        }
    }
}