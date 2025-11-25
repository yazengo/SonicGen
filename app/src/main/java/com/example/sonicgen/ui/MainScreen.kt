package com.example.sonicgen.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.sonicgen.AudioEngine
import com.example.sonicgen.R

@Composable
fun MainScreen(audioEngine: AudioEngine) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                NavigationBarItem(
                    icon = { Icon(painter = painterResource(id = R.drawable.ic_sine), contentDescription = null) },
                    label = { Text(stringResource(R.string.nav_sine)) },
                    selected = currentDestination?.hierarchy?.any { it.route == "sine" } == true,
                    onClick = {
                        navController.navigate("sine") {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
                NavigationBarItem(
                    icon = { Icon(painter = painterResource(id = R.drawable.ic_sweep), contentDescription = null) },
                    label = { Text(stringResource(R.string.nav_sweep)) },
                    selected = currentDestination?.hierarchy?.any { it.route == "sweep" } == true,
                    onClick = {
                        navController.navigate("sweep") {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
                NavigationBarItem(
                    icon = { Icon(painter = painterResource(id = R.drawable.ic_noise), contentDescription = null) },
                    label = { Text(stringResource(R.string.nav_noise)) },
                    selected = currentDestination?.hierarchy?.any { it.route == "noise" } == true,
                    onClick = {
                        navController.navigate("noise") {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "sine",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("sine") { SineScreen(audioEngine) }
            composable("sweep") { SweepScreen(audioEngine) }
            composable("noise") { NoiseScreen(audioEngine) }
        }
    }
}
