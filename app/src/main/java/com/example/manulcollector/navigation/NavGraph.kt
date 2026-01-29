package com.example.manulcollector.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.manulcollector.screens.about.AboutScreen
import com.example.manulcollector.screens.collection.CollectionScreen
import com.example.manulcollector.screens.post.PostDetailsScreen
import com.example.manulcollector.screens.post.PostEditorScreen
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
        composable(Routes.COLLECTION) { CollectionScreen(navController) }
        composable(Routes.PROFILE) { ProfileScreen() }
        composable(Routes.SYNC) { SyncScreen() }
        composable(Routes.ABOUT) { AboutScreen() }
        composable(Routes.POST_ADD) { PostEditorScreen(onClose = { navController.popBackStack() }) }
        composable(
            Routes.POST_EDIT,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            PostEditorScreen(
                postId = id,
                onClose = { navController.popBackStack() }
            )
        }
        composable(
            Routes.POST_DETAILS,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            PostDetailsScreen(
                postId = id,
                onEdit = { navController.navigate("post/edit/$id") },
                onClose = { navController.popBackStack() }
            )
        }
    }
}
