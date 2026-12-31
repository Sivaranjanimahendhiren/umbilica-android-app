package com.example.umbilica.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.umbilica.ui.calendar.CalendarScreen
import com.example.umbilica.ui.calendar.CalendarViewModel
import com.example.umbilica.ui.community.CommunityScreen
import com.example.umbilica.ui.dashboard.DashboardScreen
import com.example.umbilica.ui.dashboard.DashboardViewModel
import com.example.umbilica.ui.discover.DiscoverScreen
import com.example.umbilica.ui.theme.DarkPink
import com.example.umbilica.ui.theme.DeepBerry
import com.example.umbilica.ui.theme.PinkSecondaryContainer
import com.example.umbilica.ui.theme.PremiumWhite
import com.example.umbilica.ui.tools.AiMedicalAnalyserScreen
import com.example.umbilica.ui.tools.BumpieJournalScreen
import com.example.umbilica.ui.tools.ContractionTimerScreen
import com.example.umbilica.ui.tools.DoctorConnectScreen
import com.example.umbilica.ui.tools.DocumentVaultScreen
import com.example.umbilica.ui.tools.EmergencySosScreen
import com.example.umbilica.ui.tools.HospitalFinderScreen
import com.example.umbilica.ui.tools.IsItSafeScreen
import com.example.umbilica.ui.tools.KickTrackerScreen
import com.example.umbilica.ui.tools.MentalWellnessScreen
import com.example.umbilica.ui.tools.SmartwatchVitalsScreen
import com.example.umbilica.ui.tools.SymptomLoggerScreen
import com.example.umbilica.ui.tools.ToolsScreen

data class NavigationTabItem(
    val route: AppRoute,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun MainNavigation(
    modifier: Modifier = Modifier,
    dashboardViewModel: DashboardViewModel = viewModel(),
    calendarViewModel: CalendarViewModel = viewModel()
) {
    val backStack = rememberNavBackStack(AppRoute.Dashboard)
    val currentRoute = backStack.lastOrNull() as? AppRoute ?: AppRoute.Dashboard

    val navigationItems = listOf(
        NavigationTabItem(
            route = AppRoute.Dashboard,
            title = "Home",
            selectedIcon = Icons.Rounded.Home,
            unselectedIcon = Icons.Outlined.Home
        ),
        NavigationTabItem(
            route = AppRoute.Community,
            title = "Community",
            selectedIcon = Icons.AutoMirrored.Rounded.Chat,
            unselectedIcon = Icons.AutoMirrored.Outlined.Chat
        ),
        NavigationTabItem(
            route = AppRoute.Calendar,
            title = "Calendar",
            selectedIcon = Icons.Rounded.CalendarMonth,
            unselectedIcon = Icons.Outlined.CalendarMonth
        ),
        NavigationTabItem(
            route = AppRoute.Discover,
            title = "Discover",
            selectedIcon = Icons.Rounded.Explore,
            unselectedIcon = Icons.Outlined.Explore
        ),
        NavigationTabItem(
            route = AppRoute.Tools,
            title = "Tools",
            selectedIcon = Icons.Rounded.GridView,
            unselectedIcon = Icons.Outlined.GridView
        )
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                containerColor = PremiumWhite,
                tonalElevation = 8.dp
            ) {
                navigationItems.forEach { item ->
                    val isSelected = currentRoute == item.route
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            if (currentRoute != item.route) {
                                backStack.clear()
                                backStack.add(item.route)
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.title
                            )
                        },
                        label = {
                            Text(
                                text = item.title,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = DarkPink,
                            selectedTextColor = DarkPink,
                            indicatorColor = PinkSecondaryContainer,
                            unselectedIconColor = DeepBerry.copy(alpha = 0.6f),
                            unselectedTextColor = DeepBerry.copy(alpha = 0.6f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.padding(innerPadding),
            entryProvider = { route ->
                when (route) {
                    is AppRoute.Dashboard -> NavEntry(route) {
                        DashboardScreen(viewModel = dashboardViewModel)
                    }
                    is AppRoute.Community -> NavEntry(route) {
                        CommunityScreen()
                    }
                    is AppRoute.Calendar -> NavEntry(route) {
                        CalendarScreen(viewModel = calendarViewModel)
                    }
                    is AppRoute.Discover -> NavEntry(route) {
                        DiscoverScreen()
                    }
                    is AppRoute.Tools -> NavEntry(route) {
                        ToolsScreen(
                            onNavigateToRoute = { subRoute ->
                                backStack.add(subRoute)
                            }
                        )
                    }
                    is AppRoute.KickTracker -> NavEntry(route) {
                        KickTrackerScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.ContractionTimer -> NavEntry(route) {
                        ContractionTimerScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.IsItSafe -> NavEntry(route) {
                        IsItSafeScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.SmartwatchVitals -> NavEntry(route) {
                        SmartwatchVitalsScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.BumpieJournal -> NavEntry(route) {
                        BumpieJournalScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.SymptomLogger -> NavEntry(route) {
                        SymptomLoggerScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.DocumentVault -> NavEntry(route) {
                        DocumentVaultScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.HospitalFinder -> NavEntry(route) {
                        HospitalFinderScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.AiMedicalAnalyser -> NavEntry(route) {
                        AiMedicalAnalyserScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.DoctorConnect -> NavEntry(route) {
                        DoctorConnectScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.EmergencySos -> NavEntry(route) {
                        EmergencySosScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    is AppRoute.MentalWellness -> NavEntry(route) {
                        MentalWellnessScreen(
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                    else -> NavEntry(route) {
                        ToolsScreen(
                            onNavigateToRoute = { subRoute ->
                                backStack.add(subRoute)
                            }
                        )
                    }
                }
            }
        )
    }
}
