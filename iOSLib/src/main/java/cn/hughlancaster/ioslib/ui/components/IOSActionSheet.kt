package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.delay


data class IOSActionSheetItem(
    val title: String,
    val isDestructive: Boolean = false,
    val onClick: () -> Unit
)


@Composable
fun IOSActionSheet(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    title: String? = null,
    message: String? = null,
    actions: List<IOSActionSheetItem>,
    cancelText: String = "Cancel",
    isDarkTheme: Boolean = isSystemInDarkTheme()
) {
    
    var isDialogVisible by remember { mutableStateOf(visible) }

    LaunchedEffect(visible) {
        if (visible) {
            isDialogVisible = true
        } else {
            
            delay(400)
            isDialogVisible = false
        }
    }

    if (isDialogVisible) {
        Dialog(
            onDismissRequest = onDismissRequest,
            properties = DialogProperties(
                usePlatformDefaultWidth = false, 
                decorFitsSystemWindows = false   
            )
        ) {
            
            val animatedAlpha by animateFloatAsState(
                targetValue = if (visible) 1f else 0f,
                animationSpec = IOSPhysics.interactiveSpring(),
                label = "ScrimAlpha"
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.45f * animatedAlpha))
                    .pointerInput(Unit) {
                        
                        detectTapGestures { onDismissRequest() }
                    },
                contentAlignment = Alignment.BottomCenter
            ) {
                
                AnimatedVisibility(
                    visible = visible,
                    enter = slideInVertically(
                        initialOffsetY = { it },
                        animationSpec = IOSPhysics.modalSpring()
                    ),
                    exit = slideOutVertically(
                        targetOffsetY = { it },
                        animationSpec = IOSPhysics.modalSpring()
                    )
                ) {
                    val cornerShape = RoundedCornerShape(20.dp) 

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .navigationBarsPadding() 
                            .padding(bottom = 16.dp) 
                    ) {
                        
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .liquidGlass(shape = cornerShape, isDarkTheme = isDarkTheme)
                                
                                .clip(cornerShape)
                        ) {
                            
                            if (title != null || message != null) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    val textColor = if (isDarkTheme) Color(0x99FFFFFF) else Color(0x99000000)
                                    if (title != null) {
                                        BasicText(
                                            text = title,
                                            style = TextStyle(
                                                color = textColor,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                textAlign = TextAlign.Center
                                            )
                                        )
                                    }
                                    if (message != null) {
                                        if (title != null) Spacer(modifier = Modifier.height(4.dp))
                                        BasicText(
                                            text = message,
                                            style = TextStyle(
                                                color = textColor,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Normal,
                                                textAlign = TextAlign.Center
                                            )
                                        )
                                    }
                                }
                            }

                            
                            actions.forEachIndexed { index, item ->
                                if (index > 0 || title != null || message != null) {
                                    IOSDivider(isDarkTheme)
                                }
                                IOSActionButton(
                                    text = item.title,
                                    isDestructive = item.isDestructive,
                                    isDarkTheme = isDarkTheme,
                                    onClick = item.onClick
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .liquidGlass(shape = cornerShape, isDarkTheme = isDarkTheme)
                                .clip(cornerShape)
                        ) {
                            IOSActionButton(
                                text = cancelText,
                                isBold = true,
                                isDarkTheme = isDarkTheme,
                                onClick = onDismissRequest
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun IOSActionButton(
    text: String,
    isDestructive: Boolean = false,
    isBold: Boolean = false,
    isDarkTheme: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    
    val contentColor = when {
        isDestructive -> Color(0xFFFF3B30) 
        else -> Color(0xFF0A7AFF)          
    }

    
    val highlightColor = if (isPressed) {
        if (isDarkTheme) Color.White.copy(alpha = 0.15f) else Color.Black.copy(alpha = 0.08f)
    } else {
        Color.Transparent
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(highlightColor)
            .clickable(
                interactionSource = interactionSource,
                indication = null, 
                onClick = onClick
            )
            .padding(vertical = 18.dp),
        contentAlignment = Alignment.Center
    ) {
        BasicText(
            text = text,
            maxLines = 1,
            style = TextStyle(
                color = contentColor,
                fontSize = 20.sp,
                fontWeight = if (isBold) FontWeight.SemiBold else FontWeight.Normal,
                textAlign = TextAlign.Center,
                letterSpacing = (-0.24).sp
            ),
            overflow = TextOverflow.Ellipsis
        )
    }
}



