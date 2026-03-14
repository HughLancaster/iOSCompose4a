package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun IOSSegmentedControl(
    items: List<String>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color(0xFFEFEFF0), 
    thumbColor: Color = Color.White,
    activeTextColor: Color = Color.Black,
    inactiveTextColor: Color = Color.Gray
) {
    
    val containerShape = RoundedCornerShape(8.dp)
    val thumbShape = RoundedCornerShape(6.dp)

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(32.dp)
            .background(backgroundColor, containerShape)
            .padding(2.dp) 
    ) {
        
        val segmentWidth = maxWidth / items.size

        
        val thumbOffset by animateDpAsState(
            targetValue = segmentWidth * selectedIndex,
            animationSpec = IOSPhysics.interactiveSpring(), 
            label = "thumbOffset"
        )

        
        Box(
            modifier = Modifier
                .width(segmentWidth)
                .fillMaxHeight()
                .offset(x = thumbOffset)
                .shadow(
                    elevation = 2.dp,
                    shape = thumbShape,
                    ambientColor = Color.Black.copy(alpha = 0.1f),
                    spotColor = Color.Black.copy(alpha = 0.15f)
                )
                .background(thumbColor, thumbShape)
        )

        
        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            items.forEachIndexed { index, text ->
                val isSelected = (index == selectedIndex)

                
                val textColor by animateColorAsState(
                    targetValue = if (isSelected) activeTextColor else inactiveTextColor,
                    animationSpec = IOSPhysics.colorSpring,
                    label = "textColor"
                )

                Box(
                    modifier = Modifier
                        .weight(1f) 
                        .fillMaxHeight()
                        .clip(thumbShape) 
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null, 
                            onClick = { onItemSelected(index) }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = text,
                        color = textColor,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}