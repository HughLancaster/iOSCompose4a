package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.BasicText

@Composable
fun IOSTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    val bgColor = if (isDarkTheme) Color(0x1AFFFFFF) else Color(0x0C000000)
    val textColor = if (isDarkTheme) Color.White else Color.Black
    val borderColor = if (isFocused) Color(0xFF0A7AFF) else Color.Transparent

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .height(36.dp)
            .background(bgColor, RoundedCornerShape(10.dp))
            .border(if (isFocused) 1.5.dp else 0.dp, borderColor, RoundedCornerShape(10.dp)),
        textStyle = TextStyle(color = textColor, fontSize = 17.sp),
        interactionSource = interactionSource,
        keyboardOptions = keyboardOptions,
        cursorBrush = SolidColor(Color(0xFF0A7AFF)),
        singleLine = true,
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier.padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    if (value.isEmpty()) {
                        BasicText(
                            text = placeholder,
                            style = TextStyle(color = if (isDarkTheme) Color(0x4DFFFFFF) else Color(0x4D000000), fontSize = 17.sp)
                        )
                    }
                    innerTextField()
                }

                
                AnimatedVisibility(visible = isFocused && value.isNotEmpty(), enter = fadeIn(), exit = fadeOut()) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .background(Color(0x4D000000), RoundedCornerShape(8.dp))
                            .clickable { onValueChange("") },
                        contentAlignment = Alignment.Center
                    ) {
                        BasicText("×", style = TextStyle(color = Color.White, fontSize = 12.sp))
                    }
                }
            }
        }
    )
}