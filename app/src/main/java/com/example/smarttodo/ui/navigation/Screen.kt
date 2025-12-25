package com.example.smarttodo.ui.navigation

sealed class Screen(val route: String) {
    data object Onboarding : Screen("onboarding")
    data object TaskList : Screen("task_list")
    data object AddEditTask : Screen("add_edit_task?taskId={taskId}") {
        fun createRoute(taskId: Int? = null): String {
            return if (taskId != null) "add_edit_task?taskId=$taskId" else "add_edit_task"
        }
    }
}
