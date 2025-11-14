package com.example.jaldrishti

import RainwaterFeasibilityScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun Navigation(authViewModel: AuthViewModel) {
    val navController = rememberNavController()

    // Check Firebase login state
    val currentUser = FirebaseAuth.getInstance().currentUser
    val startDestination = if (currentUser != null) {
        "MainPage" 
    } else {
        "FrontPage"
    }

    NavHost(navController, startDestination = startDestination) {

        composable("FrontPage") {
            JalDrishtiProfessionalCover(navController)
        }

        composable("SignUpPage") {
            SignUpScreen(navController, authViewModel)
        }

        composable("LoginScreenPage") {
            LoginScreen(navController, authViewModel)
        }

        composable("ForgetPage") {
            ForgotPasswordScreen()
        }

        composable("MainPage") {
            JalDrishtiApp(navController)
        }

        composable("FeasibleResult") {
            RainwaterFeasibilityScreen(navController)
        }

        composable("FeasiblePage") {
            FeasibilityPage(navController)
        }

        composable("Notify") {
            NotificationScreen()
        }

        composable("Forget") {
            ForgotPasswordScreen()
        }

        composable("AwarenessScreen") { AwarenessPage() }

        composable("vendor"){
            vendor(navController)
        }

        composable("dashboard"){
            AnalysisScreen(navController)
        }

        composable("ar"){
            Arpage(navController)
        }
    }
}
