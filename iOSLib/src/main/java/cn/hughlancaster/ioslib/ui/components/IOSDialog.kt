package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.delay

@Composable
fun IOSDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    title: String,
    message: String? = null,
    actions: List<IOSActionSheetItem>, 
    isDarkTheme: Boolean = isSystemInDarkTheme()
) {
    var isDialogVisible by remember { mutableStateOf(visible) }

    LaunchedEffect(visible) {
        if (visible) isDialogVisible = true
        else { delay(300); isDialogVisible = false } 
    }

    if (isDialogVisible) {
        Dialog(
            onDismissRequest = onDismissRequest,
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            val animatedAlpha by animateFloatAsState(
                targetValue = if (visible) 1f else 0f,
                animationSpec = IOSPhysics.interactiveSpring(), label = "alpha"
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f * animatedAlpha)),
                contentAlignment = Alignment.Center
            ) {
                AnimatedVisibility(
                    visible = visible,
                    enter = scaleIn(initialScale = 1.15f, animationSpec = IOSPhysics.modalSpring()) + fadeIn(),
                    exit = scaleOut(targetScale = 0.85f, animationSpec = IOSPhysics.modalSpring()) + fadeOut()
                ) {
                    val cornerShape = RoundedCornerShape(22.dp)
                    Column(
                        modifier = Modifier
                            .width(280.dp)
                            .liquidGlass(shape = cornerShape, isDarkTheme = isDarkTheme)
                            .clip(cornerShape)
                    ) {
                        
                        Column(
                            modifier = Modifier.padding(top = 20.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            BasicText(
                                text = title,
                                style = TextStyle(
                                    color = if (isDarkTheme) Color.White else Color.Black,
                                    fontSize = 17.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center
                                )
                            )
                            if (message != null) {
                                Spacer(modifier = Modifier.height(4.dp))
                                BasicText(
                                    text = message,
                                    style = TextStyle(
                                        color = if (isDarkTheme) Color(0x99FFFFFF) else Color(0x99000000),
                                        fontSize = 13.sp, fontWeight = FontWeight.Normal, textAlign = TextAlign.Center
                                    )
                                )
                            }
                        }

                        IOSDivider(isDarkTheme)

                        
                        if (actions.size == 2) {
                            Row(modifier = Modifier.fillMaxWidth().height(44.dp)) {
                                Box(modifier = Modifier.weight(1f)) { IOSDialogButton(actions[0], isDarkTheme) }
                                Box(modifier = Modifier.width(0.5.dp).fillMaxHeight().background(if (isDarkTheme) Color(0x33FFFFFF) else Color(0x26000000)))
                                Box(modifier = Modifier.weight(1f)) { IOSDialogButton(actions[1], isDarkTheme, isBold = true) }
                            }
                        } else {
                            actions.forEachIndexed { index, item ->
                                IOSDialogButton(item, isDarkTheme, isBold = index == actions.lastIndex)
                                if (index < actions.lastIndex) IOSDivider(isDarkTheme)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun IOSDialogButton(item: IOSActionSheetItem, isDarkTheme: Boolean, isBold: Boolean = false) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val bgColor = if (isPressed) {
        if (isDarkTheme) Color.White.copy(alpha = 0.15f) else Color.Black.copy(alpha = 0.08f)
    } else Color.Transparent

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .background(bgColor)
            .clickable(interactionSource = interactionSource, indication = null, onClick = item.onClick),
        contentAlignment = Alignment.Center
    ) {
        BasicText(
            text = item.title,
            style = TextStyle(
                color = if (item.isDestructive) Color(0xFFFF3B30) else Color(0xFF0A7AFF),
                fontSize = 17.sp,
                fontWeight = if (isBold) FontWeight.SemiBold else FontWeight.Normal
            )
        )
    }
}

@Composable
fun IOSDivider(isDarkTheme: Boolean) {
    Box(modifier = Modifier.fillMaxWidth().height(0.5.dp).background(if (isDarkTheme) Color(0x33FFFFFF) else Color(0x26000000)))
}