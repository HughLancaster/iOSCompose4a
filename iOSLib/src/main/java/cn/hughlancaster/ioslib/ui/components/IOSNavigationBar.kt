package cn.hughlancaster.ioslib.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IOSNavigationBar(
    title: String,
    modifier: Modifier = Modifier,
    leftAction: @Composable (() -> Unit)? = null,
    rightAction: @Composable (() -> Unit)? = null,
    isScrolled: Boolean = true, 
    isDarkTheme: Boolean = false
) {
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .liquidGlass(
                enabled = isScrolled, 
                shape = RoundedCornerShape(0.dp),
                isDarkTheme = isDarkTheme,
                elevation = 0.dp
            )
    ) {
        Spacer(modifier = Modifier.windowInsetsTopHeight(WindowInsets.statusBars))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            
            BasicText(
                text = title,
                style = TextStyle(
                    color = if (isDarkTheme) Color.White else Color.Black,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            
            if (leftAction != null) {
                Box(modifier = Modifier.align(Alignment.CenterStart)) {
                    leftAction()
                }
            }

            
            if (rightAction != null) {
                Box(modifier = Modifier.align(Alignment.CenterEnd)) {
                    rightAction()
                }
            }
        }

        
        AnimatedVisibility(visible = isScrolled, enter = fadeIn(), exit = fadeOut()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(0.5.dp)
                    .background(if (isDarkTheme) Color(0x33FFFFFF) else Color(0x26000000))
            )
        }
    }
}
