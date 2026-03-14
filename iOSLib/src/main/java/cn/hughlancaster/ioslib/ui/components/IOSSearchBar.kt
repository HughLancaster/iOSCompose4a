package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IOSSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search",
    isDarkTheme: Boolean = false
) {
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    
    val bgColor = if (isDarkTheme) Color(0x3D767680) else Color(0x1F767680)
    val textColor = if (isDarkTheme) Color.White else Color.Black
    val placeholderColor = if (isDarkTheme) Color(0x99EBEBF5) else Color(0x993C3C43)
    val iconColor = placeholderColor

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(36.dp), 
        verticalAlignment = Alignment.CenterVertically
    ) {
        
        
        
        BasicTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(bgColor, RoundedCornerShape(10.dp))
                .focusRequester(focusRequester),
            textStyle = TextStyle(color = textColor, fontSize = 17.sp),
            interactionSource = interactionSource,
            singleLine = true,
            cursorBrush = SolidColor(Color(0xFF0A7AFF)), 
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = "Search",
                        tint = iconColor,
                        modifier = Modifier.size(20.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    
                    Box(modifier = Modifier.weight(1f)) {
                        if (query.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = TextStyle(color = placeholderColor, fontSize = 17.sp)
                            )
                        }
                        innerTextField()
                    }

                    
                    AnimatedVisibility(
                        visible = query.isNotEmpty(),
                        enter = fadeIn(tween(150)) + scaleIn(tween(150)), 
                        exit = fadeOut(tween(150)) + scaleOut(tween(150))
                    ) {
                        Box(
                            modifier = Modifier
                                .size(18.dp) 
                                .clip(CircleShape)
                                .background(if (isDarkTheme) Color(0x4DEBEBF5) else Color(0x4D3C3C43))
                                .clickable { onQueryChange("") },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Clear",
                                tint = if (isDarkTheme) Color(0xFF1C1C1E) else Color.White, 
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    }
                }
            }
        )

        
        
        
        AnimatedVisibility(
            visible = isFocused || query.isNotEmpty(),
            enter = expandHorizontally(
                animationSpec = spring(dampingRatio = 0.8f, stiffness = 400f),
                expandFrom = Alignment.End
            ) + fadeIn(),
            exit = shrinkHorizontally(
                animationSpec = spring(dampingRatio = 0.8f, stiffness = 400f),
                shrinkTowards = Alignment.End
            ) + fadeOut()
        ) {
            Text(
                text = "Cancel",
                style = TextStyle(
                    color = Color(0xFF0A7AFF), 
                    fontSize = 17.sp
                ),
                modifier = Modifier
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null 
                    ) {
                        onQueryChange("")
                        focusManager.clearFocus()
                    }
                    .padding(start = 12.dp)
            )
        }
    }
}