package com.example.bottomnavjetpackcompapp.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavigationBar(navController: NavController) {

    // 1- The Items of Bottom Nav Bar
    val navItems = listOf(NavItem.Home, NavItem.Profile, NavItem.Settings)

    // Synchronization between avigateBar and Current Screen
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    // currentBackStackEntryAsState() -> Returns the current back stack entry as a reactive State.
    // Recomposes automatically on navigation changes, used to track the active route.

    // Current Route
    val currentRoute = navBackStackEntry?.destination?.route
    // Holds the current screen's route as a String.
    // Used to compare against nav items and highlight the active one in the bottom bar.

    // 2- Create the state variable that persists across recompositions
    var selectedItem = navItems.indexOfFirst { it.path == currentRoute }
    var selectedNavItem by rememberSaveable {
        mutableStateOf(if(selectedItem >= 0) selectedItem else 0)
    }

    // 3- Navigation Bar
    NavigationBar() {
        navItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedNavItem == index,
                onClick = {
                    // On nav item click: update selected index, then navigate to the target route.
                    selectedNavItem = index

                    // Handling the navigation to the Profile Screen
                    // Passing Arguments between the screens
                    val route = if(item.path == NavRoute.Profile.path){
                        NavRoute.Profile.path.plus("/123/true")
                    }else {
                        item.path
                    }

                    navController.navigate(route){
                        navController.graph.startDestinationRoute?.let {
                            route -> popUpTo(route){
                            // popUpTo(startDestination) clears the back stack up to the root, keeping it clean.
                                saveState = true
                            // saveState/restoreState preserve each tab's state when switching.
                            }
                        }
                        launchSingleTop = true
                        // launchSingleTop prevents duplicate instances of the same destination.
                        restoreState = true
                        // restores the saved in state for the destination if it was previously saved
                    }
                },
                icon = {
                    Icon(imageVector = item.icon, contentDescription = item.title)
                },
                label = { Text(item.title) }
            )
        }

    }
}
