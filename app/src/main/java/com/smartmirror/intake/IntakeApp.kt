package com.smartmirror.intake

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.smartmirror.intake.ui.navigation.IntakeNavGraph
import com.smartmirror.intake.ui.theme.SmartMirrorIntakeTheme

@Composable
fun IntakeApp() {
    SmartMirrorIntakeTheme {
        val navController = rememberNavController()
        IntakeNavGraph(navController = navController)
    }
}
