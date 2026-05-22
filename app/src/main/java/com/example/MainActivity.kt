package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppDatabase
import com.example.data.AppRepository
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.screens.*
import com.example.viewmodel.AppScreen
import com.example.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val mainViewModel = MainViewModel(application)

                // Master Stateful content coordinator
                AppContentCoordinator(viewModel = mainViewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppContentCoordinator(viewModel: MainViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    var showMoreMenuSheet by remember { mutableStateOf(false) }

    // Scaffold holding all screens
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            AnimatedVisibility(
                visible = true, // bottom bar always persists beautifully except in full focus modes handled separately
                enter = slideInVertically(initialOffsetY = { it }),
                exit = slideOutVertically(targetOffsetY = { it })
            ) {
                BottomFloatingNavigationBar(
                    activeScreen = currentScreen,
                    onTabClick = { screen ->
                        if (screen == AppScreen.MORE) {
                            showMoreMenuSheet = true
                        } else {
                            viewModel.updateScreen(screen)
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 0.dp) // padding handled responsively per view with bottom nav overlay spacing
        ) {
            // Render active sub-view with crisp crossfade animation
            Crossfade(
                targetState = currentScreen,
                animationSpec = tween(400, easing = EaseInOutCubic),
                label = "screentransition"
            ) { target ->
                when (target) {
                    AppScreen.HOME -> HomeScreen(viewModel = viewModel)
                    AppScreen.QURAN -> QuranScreen(viewModel = viewModel)
                    AppScreen.DHIKR -> DhikrScreen(viewModel = viewModel)
                    AppScreen.BELAJAR -> BelajarScreen(viewModel = viewModel)
                    AppScreen.ASSISTANT -> AssistantScreen(viewModel = viewModel)
                    AppScreen.QUIZ -> QuizScreen(viewModel = viewModel)
                    AppScreen.PROPHET -> ProphetScreen(viewModel = viewModel)
                    AppScreen.AMAL -> AmalScreen(viewModel = viewModel)
                    AppScreen.SLEEP -> SleepScreen(viewModel = viewModel)
                    AppScreen.PRAYER -> PrayerScreen(viewModel = viewModel)
                    else -> HomeScreen(viewModel = viewModel)
                }
            }
        }
    }

    // "More Menu" (Fitur Lain) Slide BottomSheet Modal panel
    if (showMoreMenuSheet) {
        ModalBottomSheet(
            onDismissRequest = { showMoreMenuSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(top = 10.dp, bottom = 44.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header indicator
                Box(
                    modifier = Modifier
                        .size(40.dp, 4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f))
                )

                Text(
                    text = "Arsip Fitur Damai Islami",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    ),
                    textAlign = TextAlign.Center
                )

                // Grid layout details for more screens
                val moreShorcutsList = listOf(
                    MoreShortcut("AI Asisten", Icons.Outlined.Psychology, AppScreen.ASSISTANT, Color(0xFF1E5231)),
                    MoreShortcut("Kuis Infinity", Icons.Outlined.EmojiEvents, AppScreen.QUIZ, Color(0xFFD8A824)),
                    MoreShortcut("Kisah 25 Nabi", Icons.Outlined.HistoryEdu, AppScreen.PROPHET, Color(0xFF7A4E37)),
                    MoreShortcut("Donasi Amal", Icons.Outlined.VolunteerActivism, AppScreen.AMAL, Color(0xFFC05C72)),
                    MoreShortcut("Audio Sleep", Icons.Outlined.MusicNote, AppScreen.SLEEP, Color(0xFF3F51B5)),
                    MoreShortcut("Kompas Kiblat", Icons.Outlined.MyLocation, AppScreen.PRAYER, Color(0xFF0F1B12))
                )

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    moreShorcutsList.chunked(3).forEach { chunk ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            chunk.forEach { item ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                                        .testTag("more_shortcut_${item.screen.name.lowercase()}")
                                        .clickable {
                                            viewModel.updateScreen(item.screen)
                                            showMoreMenuSheet = false
                                        }
                                        .padding(vertical = 14.dp, horizontal = 4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(40.dp)
                                                .clip(CircleShape)
                                                .background(item.color.copy(alpha = 0.1f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = item.icon,
                                                contentDescription = item.title,
                                                tint = item.color,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = item.title,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            textAlign = TextAlign.Center,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class MoreShortcut(
    val title: String,
    val icon: ImageVector,
    val screen: AppScreen,
    val color: Color
)

@Composable
fun BottomFloatingNavigationBar(
    activeScreen: AppScreen,
    onTabClick: (AppScreen) -> Unit
) {
    // Beautiful, custom compact floating capsule bottom bar sitting on top of contents safely
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(24.dp),
        tonalElevation = 6.dp,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp, horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val items = listOf(
                NavItem("Beranda", Icons.Outlined.Home, Icons.Filled.Home, AppScreen.HOME),
                NavItem("Al-Qur'an", Icons.Outlined.MenuBook, Icons.Filled.MenuBook, AppScreen.QURAN),
                NavItem("Dzikir", Icons.Outlined.Fingerprint, Icons.Filled.Fingerprint, AppScreen.DHIKR),
                NavItem("Edukasi", Icons.Outlined.School, Icons.Filled.School, AppScreen.BELAJAR),
                NavItem("Menu Lain", Icons.Outlined.MoreHoriz, Icons.Filled.MoreHoriz, AppScreen.MORE)
            )

            items.forEach { item ->
                val isActive = if (item.screen == AppScreen.MORE) false else activeScreen == item.screen
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .testTag("nav_${item.screen.name.lowercase()}")
                        .clickable { onTabClick(item.screen) }
                        .padding(vertical = 8.dp, horizontal = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = if (isActive) item.activeIcon else item.inactiveIcon,
                            contentDescription = item.label,
                            tint = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.label,
                            fontSize = 10.sp,
                            fontWeight = if (isActive) FontWeight.ExtraBold else FontWeight.Medium,
                            color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }
    }
}

data class NavItem(
    val label: String,
    val inactiveIcon: ImageVector,
    val activeIcon: ImageVector,
    val screen: AppScreen
)
