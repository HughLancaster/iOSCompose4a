package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class IOSTabItem(val title: String, val icon: ImageVector)

@Composable
fun IOSTabBar(
    items: List<IOSTabItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    isDarkTheme: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .liquidGlass(isDarkTheme = isDarkTheme, elevation = 16.dp)
            .navigationBarsPadding() 
            .height(56.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEachIndexed { index, item ->
            val isSelected = selectedIndex == index
            var isPressed by remember { mutableStateOf(false) }

            
            val color by animateColorAsState(
                targetValue = if (isSelected) Color(0xFF0A7AFF) else if (isDarkTheme) Color(0x99FFFFFF) else Color(0x99000000),
                animationSpec = IOSPhysics.colorSpring, label = "color"
            )
            val scale by animateFloatAsState(
                targetValue = if (isPressed) 0.85f else 1f, 
                animationSpec = IOSPhysics.interactiveSpring(), label = "scale"
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .graphicsLayer { scaleX = scale; scaleY = scale }
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onPress = {
                                isPressed = true
                                tryAwaitRelease()
                                isPressed = false
                            },
                            onTap = { onSelect(index) }
                        )
                    },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                

                Icon(
                    imageVector = item.icon,
                    contentDescription = item.title,
                    tint = color,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.height(2.dp))
                BasicText(
                    text = item.title,
                    style = TextStyle(color = color, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                )
            }
        }
    }
}