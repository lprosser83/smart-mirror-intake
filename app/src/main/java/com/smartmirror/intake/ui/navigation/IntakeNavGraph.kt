package com.smartmirror.intake.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.smartmirror.intake.ui.screens.FormCompleteScreen
import com.smartmirror.intake.ui.screens.IntakeFormScreen
import com.smartmirror.intake.viewmodel.IntakeFormViewModel

object IntakeRoutes {
    const val FORM = "intake_form"
    const val COMPLETE = "form_complete"
}

@Composable
fun IntakeNavGraph(
    navController: NavHostController,
    viewModel: IntakeFormViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = IntakeRoutes.FORM
    ) {
        composable(IntakeRoutes.FORM) {
            IntakeFormScreen(
                viewModel = viewModel,
                onFormComplete = {
                    navController.navigate(IntakeRoutes.COMPLETE) {
                        popUpTo(IntakeRoutes.FORM) { inclusive = true }
                    }
                },
                onExit = {
                    // In a full app, this would navigate back to the main mirror screen
                    // For now, the back press at the first question does nothing
                }
            )
        }
        composable(IntakeRoutes.COMPLETE) {
            FormCompleteScreen(
                onDone = {
                    // In a full app, navigate to the main mirror screen
                    // For the prototype, restart the form
                    navController.navigate(IntakeRoutes.FORM) {
                        popUpTo(IntakeRoutes.COMPLETE) { inclusive = true }
                    }
                }
            )
        }
    }
}
