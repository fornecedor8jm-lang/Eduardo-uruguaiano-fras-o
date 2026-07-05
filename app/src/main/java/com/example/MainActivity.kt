package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.DoctorTab
import com.example.ui.DoctorViewModel
import com.example.data.MediaItem
import com.example.ui.components.EpisodeDetailSheet
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MyListScreen
import com.example.ui.screens.SeasonsGridScreen
import com.example.ui.theme.GoldVortex
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.TardisBlue

class MainActivity : ComponentActivity() {
    private val viewModel: DoctorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                DoctorAppContainer(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorAppContainer(viewModel: DoctorViewModel) {
    val currentTab by viewModel.currentTab.collectAsState()
    val selectedItem by viewModel.selectedItem.collectAsState()
    val favorites by viewModel.favoriteIds.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = TardisBlue,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Text(
                                text = "D+",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = "Doctor+",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 20.sp
                        )
                        Text(
                            text = "CLÁSSICO",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = GoldVortex,
                            modifier = Modifier.align(Alignment.Bottom)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = Color.White
                ),
                modifier = Modifier.testTag("app_bar")
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = Color.White,
                tonalElevation = 8.dp,
                modifier = Modifier
                    .navigationBarsPadding()
                    .testTag("bottom_nav")
            ) {
                NavigationBarItem(
                    selected = currentTab == DoctorTab.HOME,
                    onClick = { viewModel.selectTab(DoctorTab.HOME) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Início") },
                    label = { Text("Início", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TardisBlue,
                        selectedTextColor = TardisBlue,
                        indicatorColor = TardisBlue.copy(alpha = 0.15f),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray
                    ),
                    modifier = Modifier.testTag("tab_home")
                )

                NavigationBarItem(
                    selected = currentTab == DoctorTab.MY_LIST,
                    onClick = { viewModel.selectTab(DoctorTab.MY_LIST) },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Minha Lista") },
                    label = { Text("Minha Lista", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TardisBlue,
                        selectedTextColor = TardisBlue,
                        indicatorColor = TardisBlue.copy(alpha = 0.15f),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray
                    ),
                    modifier = Modifier.testTag("tab_mylist")
                )

                NavigationBarItem(
                    selected = currentTab == DoctorTab.SEASONS,
                    onClick = { viewModel.selectTab(DoctorTab.SEASONS) },
                    icon = { Icon(Icons.Default.Folder, contentDescription = "Temporadas") },
                    label = { Text("Temporadas", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TardisBlue,
                        selectedTextColor = TardisBlue,
                        indicatorColor = TardisBlue.copy(alpha = 0.15f),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray
                    ),
                    modifier = Modifier.testTag("tab_seasons")
                )

                NavigationBarItem(
                    selected = currentTab == DoctorTab.ABOUT,
                    onClick = { viewModel.selectTab(DoctorTab.ABOUT) },
                    icon = { Icon(Icons.Default.Info, contentDescription = "Sobre") },
                    label = { Text("Sobre", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TardisBlue,
                        selectedTextColor = TardisBlue,
                        indicatorColor = TardisBlue.copy(alpha = 0.15f),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray
                    ),
                    modifier = Modifier.testTag("tab_about")
                )
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        // Premium Animated transitions between tabs
        AnimatedContent(
            targetState = currentTab,
            transitionSpec = {
                fadeIn() togetherWith fadeOut()
            },
            label = "tab_animation"
        ) { tab ->
            when (tab) {
                DoctorTab.HOME -> HomeScreen(
                    viewModel = viewModel,
                    modifier = Modifier.padding(innerPadding)
                )
                DoctorTab.MY_LIST -> MyListScreen(
                    viewModel = viewModel,
                    modifier = Modifier.padding(innerPadding)
                )
                DoctorTab.SEASONS -> SeasonsGridScreen(
                    viewModel = viewModel,
                    modifier = Modifier.padding(innerPadding)
                )
                DoctorTab.ABOUT -> AboutScreen(
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }

        // Bottom Sheet modal for detailed episode presentation
        selectedItem?.let { item ->
            EpisodeDetailSheet(
                item = item,
                isFavorite = favorites.contains(item.id),
                onToggleFavorite = { viewModel.toggleFavorite(item.id) },
                onDismiss = { viewModel.selectItem(null) }
            )
        }
    }
}
