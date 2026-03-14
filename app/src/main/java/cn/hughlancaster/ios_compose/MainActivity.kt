package cn.hughlancaster.ios_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AirplanemodeActive
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.hughlancaster.ios_compose.ui.theme.IOSComposeTheme
import cn.hughlancaster.ioslib.ui.components.*
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.haze

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IOSComposeTheme {
                IOSFullComponentsDemo()
            }
        }
    }
}

@Composable
fun IOSFullComponentsDemo() {
    val hazeState = remember { HazeState() }
    val isDarkTheme = isSystemInDarkTheme()

    
    var tabIndex by remember { mutableIntStateOf(0) }
    val scrollState = rememberScrollState()
    val isScrolled by derivedStateOf { scrollState.value > 0 }

    
    var searchQuery by remember { mutableStateOf("") }
    var textValue by remember { mutableStateOf("") }

    
    var airplaneMode by remember { mutableStateOf(false) }
    var volume by remember { mutableFloatStateOf(0.6f) }
    var selectedSegment by remember { mutableIntStateOf(0) }
    val segments = listOf("日", "周", "月", "年")

    
    var progress by remember { mutableFloatStateOf(0.35f) }

    
    var showActionSheet by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        
        
        
        Box(
            modifier = Modifier
                .fillMaxSize()
                .haze(state = hazeState)
                .background(Brush.linearGradient(listOf(Color(0xFFE0C3FC), Color(0xFF8EC5FC))))
        ) {
            Box(Modifier.offset((-40).dp, 150.dp).size(180.dp).background(Color(0xFFFF9A9E), CircleShape))
            Box(Modifier.offset(200.dp, 500.dp).size(220.dp).background(Color(0xFFFECFEF), CircleShape))
            Box(Modifier.offset(100.dp, 800.dp).size(150.dp).background(Color(0xFFa18cd1), CircleShape))

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("LIQUID", fontSize = 80.sp, fontWeight = FontWeight.Black, color = Color.White.copy(0.6f), modifier = Modifier.rotate(-10f))
                Text("GLASS", fontSize = 100.sp, fontWeight = FontWeight.Black, color = Color.White.copy(0.5f), modifier = Modifier.rotate(-5f))
            }
        }

        
        
        
        Scaffold(
            containerColor = Color.Transparent,
            
            topBar = {
                IOSNavigationBar(
                    title = "All Components",
                    isScrolled = isScrolled,
                    isDarkTheme = isDarkTheme,
                    rightAction = { Text("Edit", color = Color(0xFF0A7AFF), fontSize = 17.sp, modifier = Modifier.padding(end = 16.dp)) }
                )
            },
            
            bottomBar = {
                IOSTabBar(
                    items = listOf(
                        IOSTabItem("Home", Icons.Default.Home),
                        IOSTabItem("Widgets", Icons.Default.Build),
                        IOSTabItem("Profile", Icons.Default.Person)
                    ),
                    selectedIndex = tabIndex,
                    onSelect = { tabIndex = it },
                    isDarkTheme = isDarkTheme
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))

                
                
                
                
                IOSSearchBar(query = searchQuery, onQueryChange = { searchQuery = it }, isDarkTheme = isDarkTheme)

                IOSSurface(modifier = Modifier.fillMaxWidth(), elevation = 0.dp, backgroundColor = if(isDarkTheme) Color(0x33FFFFFF) else Color(0xB3FFFFFF)) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        
                        IOSTextField(
                            value = textValue,
                            onValueChange = { textValue = it },
                            placeholder = "Type something...",
                            isDarkTheme = isDarkTheme
                        )
                    }
                }

                
                
                
                Text("CONTROLS & LISTS", fontSize = 13.sp, color = Color.DarkGray, modifier = Modifier.padding(start = 16.dp).offset(y = 12.dp))

                
                IOSSegmentedControl(
                    items = segments,
                    selectedIndex = selectedSegment,
                    onItemSelected = { selectedSegment = it },
                    modifier = Modifier.fillMaxWidth()
                )

                
                IOSList(isDarkTheme = isDarkTheme) {
                    IOSListItem(
                        title = "Airplane Mode",
                        leadingIcon = { Icon(Icons.Default.AirplanemodeActive, null, tint = Color(0xFFFF9500)) },
                        trailingContent = {
                            
                            IOSSwitch(checked = airplaneMode, onCheckedChange = { airplaneMode = it }, isDarkTheme = isDarkTheme)
                        },
                        isDarkTheme = isDarkTheme,
                        onClick = { airplaneMode = !airplaneMode }
                    )

                    IOSListItem(
                        title = "Volume",
                        leadingIcon = { Icon(Icons.Default.Notifications, null, tint = Color(0xFF34C759)) },
                        trailingContent = {
                            Box(modifier = Modifier.width(120.dp)) {
                                
                                IOSSlider(value = volume, onValueChange = { volume = it }, isDarkTheme = isDarkTheme)
                            }
                        },
                        showDivider = false,
                        isDarkTheme = isDarkTheme
                    )
                }

                
                
                
                Text("MODALS", fontSize = 13.sp, color = Color.DarkGray, modifier = Modifier.padding(start = 16.dp).offset(y = 12.dp))

                IOSSurface(modifier = Modifier.fillMaxWidth(), elevation = 0.dp, backgroundColor = if(isDarkTheme) Color(0x33FFFFFF) else Color(0xB3FFFFFF)) {
                    Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        
                        IOSButton(onClick = { showActionSheet = true }) {
                            Box { Text("Action Sheet", color = Color.White) }
                        }
                        IOSButton(onClick = { showDialog = true }) {
                            Box { Text("Dialog", color = Color.White) }
                        }
                    }
                }

                
                
                
                Text("3D DATE PICKER", fontSize = 13.sp, color = Color.DarkGray, modifier = Modifier.padding(start = 16.dp).offset(y = 12.dp))
                
                IOSDatePicker(modifier = Modifier.fillMaxWidth(), isDarkTheme = isDarkTheme)

                
                
                
                Text("INDICATORS", fontSize = 13.sp, color = Color.DarkGray, modifier = Modifier.padding(start = 16.dp).offset(y = 12.dp))
                IOSSurface(modifier = Modifier.fillMaxWidth(), elevation = 0.dp, backgroundColor = if(isDarkTheme) Color(0x33FFFFFF) else Color(0xB3FFFFFF)) {
                    Row(modifier = Modifier.padding(20.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                        
                        IOSActivityIndicator()

                        
                        IOSCircularProgressIndicator(progress = progress)

                        IOSButton(onClick = { progress = (0..100).random() / 100f }) {
                            Box { Text("Change", color = Color.White) }
                        }
                    }
                }

                
                
                
                Text("PEEK & POP (LONG PRESS)", fontSize = 13.sp, color = Color.DarkGray, modifier = Modifier.padding(start = 16.dp).offset(y = 12.dp))

                
                IOSContextMenu(
                    actions = listOf(
                        IOSActionSheetItem("Copy Information", onClick = {}),
                        IOSActionSheetItem("Share Component...", onClick = {}),
                        IOSActionSheetItem("Delete", isDestructive = true, onClick = {})
                    ),
                    isDarkTheme = isDarkTheme
                ) {
                    
                    IOSSurface(
                        modifier = Modifier.fillMaxWidth().height(120.dp),
                        useLiquidGlass = true,
                        hazeState = hazeState 
                    ) {
                        Text(
                            text = "Long press me\nfor 3D Peel & Pop Menu",
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(40.dp)) 
            }
        }

        
        
        
        
        IOSActionSheet(
            visible = showActionSheet,
            onDismissRequest = { showActionSheet = false },
            title = "Export Options",
            message = "Where would you like to save this file?",
            actions = listOf(
                IOSActionSheetItem("Save to Photos", onClick = { showActionSheet = false }),
                IOSActionSheetItem("Delete", isDestructive = true, onClick = { showActionSheet = false })
            ),
            isDarkTheme = isDarkTheme
        )

        
        IOSDialog(
            visible = showDialog,
            onDismissRequest = { showDialog = false },
            title = "Allow Location",
            message = "We need your location to provide better weather recommendations.",
            actions = listOf(
                IOSActionSheetItem("Don't Allow", onClick = { showDialog = false }),
                IOSActionSheetItem("Allow Once", isDestructive = false, onClick = { showDialog = false })
            ),
            isDarkTheme = isDarkTheme
        )
    }
}