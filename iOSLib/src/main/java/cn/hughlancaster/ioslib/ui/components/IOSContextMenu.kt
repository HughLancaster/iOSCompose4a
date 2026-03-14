package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties

@Composable
fun IOSContextMenu(
    actions: List<IOSActionSheetItem>,
    isDarkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    var isMenuVisible by remember { mutableStateOf(false) }
    var isPressing by remember { mutableStateOf(false) }

    
    val scale by animateFloatAsState(
        targetValue = if (isPressing) 0.92f else 1f,
        animationSpec = IOSPhysics.interactiveSpring(), label = "scale"
    )

    Box(
        modifier = Modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressing = true
                        val released = tryAwaitRelease()
                        isPressing = false
                    },
                    onLongPress = {
                        isPressing = false
                        isMenuVisible = true
                    }
                )
            }
    ) {
        content()

        if (isMenuVisible) {
            Popup(
                alignment = androidx.compose.ui.Alignment.TopStart,
                offset = androidx.compose.ui.unit.IntOffset(0, 100), 
                onDismissRequest = { isMenuVisible = false },
                properties = PopupProperties(focusable = true)
            ) {
                val menuShape = RoundedCornerShape(12.dp)
                Column(
                    modifier = Modifier
                        .width(220.dp)
                        .liquidGlass(shape = menuShape, isDarkTheme = isDarkTheme)
                        .clip(menuShape)
                ) {
                    actions.forEachIndexed { index, item ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    isMenuVisible = false
                                    item.onClick()
                                }
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        ) {
                            BasicText(
                                text = item.title,
                                style = TextStyle(
                                    color = if (item.isDestructive) Color(0xFFFF3B30) else if (isDarkTheme) Color.White else Color.Black,
                                    fontSize = 16.sp
                                )
                            )
                        }
                        if (index < actions.lastIndex) {
                            IOSDivider(isDarkTheme)
                        }
                    }
                }
            }
        }
    }
}