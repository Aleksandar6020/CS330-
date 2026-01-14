package com.example.manulcollector.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.manulcollector.screens.about.AboutScreen
import com.example.manulcollector.screens.collection.CollectionScreen
import com.example.manulcollector.screens.profile.ProfileScreen
import com.example.manulcollector.screens.sync.SyncScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Routes.COLLECTION
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.COLLECTION) { CollectionScreen() }
        composable(Routes.PROFILE) { ProfileScreen() }
        composable(Routes.SYNC) { SyncScreen() }
        composable(Routes.ABOUT) { AboutScreen() }
    }
}
