package com.example.smarttodo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.smarttodo.ui.onboarding.OnboardingScreen
import com.example.smarttodo.ui.onboarding.OnboardingViewModel
import com.example.smarttodo.ui.task.AddEditTaskScreen
import com.example.smarttodo.ui.task.TaskListScreen

@Composable
fun SmartToDoNavGraph(
    navController: NavHostController,
    onboardingViewModel: OnboardingViewModel
) {
    val startDestination by onboardingViewModel.startDestination.collectAsState()

    if (startDestination == "loading") {
        return 
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onFinished = {
                    onboardingViewModel.completeOnboarding()
                    navController.navigate(Screen.TaskList.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.TaskList.route) {
            TaskListScreen(
                onNavigateToAddEdit = { taskId ->
                    navController.navigate(Screen.AddEditTask.createRoute(taskId))
                }
            )
        }
        
        composable(
            route = Screen.AddEditTask.route,
            arguments = listOf(navArgument("taskId") { 
                type = NavType.IntType
                defaultValue = -1 
            })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId")
            val validTaskId = if (taskId != -1) taskId else null

            AddEditTaskScreen(
                taskId = validTaskId,
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}
