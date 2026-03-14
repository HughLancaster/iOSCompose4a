package cn.hughlancaster.ioslib.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.absoluteValue
import kotlin.math.roundToInt




@OptIn(ExperimentalFoundationApi::class)
@Composable
fun IOSPicker(
    items: List<String>,
    selectedIndex: Int,
    onIndexChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false,
    itemHeight: Dp = 44.dp,
    visibleItemsCount: Int = 5 
) {
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = selectedIndex)
    val flingBehavior = rememberSnapFlingBehavior(lazyListState = listState)
    val density = LocalDensity.current
    val itemHeightPx = remember(density, itemHeight) { with(density) { itemHeight.toPx() } }

    
    var previousIndex by remember { mutableIntStateOf(selectedIndex) }
    LaunchedEffect(listState.isScrollInProgress) {
        if (!listState.isScrollInProgress) {
            val currentIndex = listState.firstVisibleItemIndex
            if (currentIndex != previousIndex && currentIndex in items.indices) {
                previousIndex = currentIndex
                onIndexChanged(currentIndex)
            }
        }
    }

    
    LaunchedEffect(selectedIndex) {
        if (!listState.isScrollInProgress && listState.firstVisibleItemIndex != selectedIndex) {
            listState.animateScrollToItem(selectedIndex)
            previousIndex = selectedIndex
        }
    }

    LazyColumn(
        state = listState,
        flingBehavior = flingBehavior,
        modifier = modifier.height(itemHeight * visibleItemsCount),
        
        contentPadding = PaddingValues(vertical = itemHeight * (visibleItemsCount / 2))
    ) {
        items(items.size) { index ->
            
            val currentCenterIndex by remember {
                derivedStateOf { listState.firstVisibleItemIndex + (listState.firstVisibleItemScrollOffset / itemHeightPx) }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(itemHeight)
                    .graphicsLayer {
                        
                        val centerOffset = (index - listState.firstVisibleItemIndex) * itemHeightPx - listState.firstVisibleItemScrollOffset
                        val fraction = centerOffset / itemHeightPx

                        
                        rotationX = -fraction * 25f
                        scaleX = 1f - (fraction.absoluteValue * 0.04f)
                        scaleY = 1f - (fraction.absoluteValue * 0.04f)
                        
                        alpha = (1f - (fraction.absoluteValue * 0.45f)).coerceIn(0f, 1f)
                        
                        translationY = -fraction * (itemHeightPx * 0.12f)
                    },
                contentAlignment = Alignment.Center
            ) {
                
                val isCenterItem = (index == currentCenterIndex.roundToInt())

                BasicText(
                    text = items[index],
                    style = TextStyle(
                        color = if (isDarkTheme) Color.White else Color.Black,
                        fontSize = 22.sp, 
                        letterSpacing = (-0.5).sp,
                        fontWeight = if (isCenterItem) FontWeight.SemiBold else FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )
                )
            }
        }
    }
}




@Composable
fun IOSDatePicker(
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false
) {
    
    var year by remember { mutableIntStateOf(2024) }
    var month by remember { mutableIntStateOf(1) }
    var day by remember { mutableIntStateOf(1) }

    val years = (1900..2100).toList()
    val months = (1..12).toList()

    
    val daysInMonth = remember(year, month) {
        when (month) {
            2 -> if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) 29 else 28
            4, 6, 9, 11 -> 30
            else -> 31
        }
    }
    val days = (1..daysInMonth).toList()

    
    LaunchedEffect(daysInMonth) {
        if (day > daysInMonth) day = daysInMonth
    }

    val itemHeight = 44.dp
    val visibleCount = 5

    Box(
        modifier = modifier
            .fillMaxWidth()
            
            .liquidGlass(isDarkTheme = isDarkTheme)
            .height(itemHeight * visibleCount),
        contentAlignment = Alignment.Center
    ) {
        
        
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .height(40.dp) 
                .background(
                    color = if (isDarkTheme) Color(0x26FFFFFF) else Color(0x12000000),
                    shape = RoundedCornerShape(8.dp)
                )
        )

        
        
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IOSPicker(
                items = years.map { "$it 年" },
                selectedIndex = year - 1900,
                onIndexChanged = { year = 1900 + it },
                modifier = Modifier.weight(1.2f),
                isDarkTheme = isDarkTheme,
                itemHeight = itemHeight,
                visibleItemsCount = visibleCount
            )
            IOSPicker(
                items = months.map { "$it 月" },
                selectedIndex = month - 1,
                onIndexChanged = { month = it + 1 },
                modifier = Modifier.weight(1f),
                isDarkTheme = isDarkTheme,
                itemHeight = itemHeight,
                visibleItemsCount = visibleCount
            )
            IOSPicker(
                items = days.map { "$it 日" },
                selectedIndex = day - 1,
                onIndexChanged = { day = it + 1 },
                modifier = Modifier.weight(1f),
                isDarkTheme = isDarkTheme,
                itemHeight = itemHeight,
                visibleItemsCount = visibleCount
            )
        }
    }
}