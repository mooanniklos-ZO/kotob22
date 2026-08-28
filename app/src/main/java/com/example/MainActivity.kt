package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.ui.screens.*
import com.example.ui.theme.ForestGreen40
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.BookViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: BookViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    MainAppScaffold(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun MainAppScaffold(viewModel: BookViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = uiState.currentTab == 0,
                    onClick = { viewModel.setTab(0) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "الرئيسية") },
                    label = { Text("الرئيسية") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = ForestGreen40,
                        indicatorColor = ForestGreen40.copy(alpha = 0.15f)
                    )
                )

                NavigationBarItem(
                    selected = uiState.currentTab == 1,
                    onClick = { viewModel.setTab(1) },
                    icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = "الكتاب") },
                    label = { Text("الكتاب") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = ForestGreen40,
                        indicatorColor = ForestGreen40.copy(alpha = 0.15f)
                    )
                )

                NavigationBarItem(
                    selected = uiState.currentTab == 2,
                    onClick = { viewModel.setTab(2) },
                    icon = { Icon(Icons.Default.Eco, contentDescription = "الدليل") },
                    label = { Text("دليل 55+") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = ForestGreen40,
                        indicatorColor = ForestGreen40.copy(alpha = 0.15f)
                    )
                )

                NavigationBarItem(
                    selected = uiState.currentTab == 3,
                    onClick = { viewModel.setTab(3) },
                    icon = { Icon(Icons.Default.Yard, contentDescription = "حديقتي") },
                    label = { Text("حديقتي") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = ForestGreen40,
                        indicatorColor = ForestGreen40.copy(alpha = 0.15f)
                    )
                )

                NavigationBarItem(
                    selected = uiState.currentTab == 4,
                    onClick = { viewModel.setTab(4) },
                    icon = { Icon(Icons.Default.Person, contentDescription = "المؤلف") },
                    label = { Text("المؤلف") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = ForestGreen40,
                        indicatorColor = ForestGreen40.copy(alpha = 0.15f)
                    )
                )
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding()),
            color = MaterialTheme.colorScheme.background
        ) {
            when (uiState.currentTab) {
                0 -> HomeScreen(
                    viewModel = viewModel,
                    onNavigateToPage = { page ->
                        viewModel.selectPage(page)
                        viewModel.setTab(1)
                    },
                    onNavigateToTab = { tab -> viewModel.setTab(tab) }
                )
                1 -> BookReaderScreen(
                    viewModel = viewModel,
                    onNavigateToPlant = {
                        viewModel.setTab(2)
                    }
                )
                2 -> CropsCatalogScreen(viewModel = viewModel)
                3 -> GardenPlannerScreen(
                    viewModel = viewModel,
                    onNavigateToCatalog = { viewModel.setTab(2) }
                )
                4 -> AuthorAboutScreen(viewModel = viewModel)
            }
        }
    }
}
