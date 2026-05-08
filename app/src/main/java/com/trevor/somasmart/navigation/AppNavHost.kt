package com.trevor.somasmart.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.trevor.somasmart.ui.screens.login.ForgotPasswordScreen
import com.trevor.somasmart.ui.screens.login.LoginScreen
import com.trevor.somasmart.ui.screens.login.TheSignUpScreen
import com.trevor.somasmart.ui.screens.onboarding.OnboardingPager
import com.trevor.somasmart.ui.screens.splash.SplashScreen
import com.trevor.somasmart.ui.screens.studentside.PaperViewer
import com.trevor.somasmart.ui.screens.studentside.StudentMainScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(onNextScreen = { isLoggedIn ->
                if (isLoggedIn) {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                } else {
                    navController.navigate(Routes.ONBOARDING1) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            })
        }
        
        composable(Routes.ONBOARDING1) {
            OnboardingPager(
                onOnboardingComplete = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.ONBOARDING1) { inclusive = true }
                    }
                },
                onSkip = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.ONBOARDING1) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onSignUpClick = {
                    navController.navigate(Routes.SIGNUP)
                },
                onForgotPasswordClick = {
                    navController.navigate(Routes.FORGOT_PASSWORD)
                }
            )
        }
        composable(Routes.SIGNUP) {
            TheSignUpScreen(
                onSignUpSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SIGNUP) { inclusive = true }
                    }
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Routes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(
                onBackToLogin = {
                    navController.popBackStack()
                }
            )
        }
        composable(Routes.HOME) {
            StudentMainScreen(parentNavController = navController)
        }
        composable(
            route = Routes.VIEWER,
            arguments = listOf(navArgument("paperId") { type = NavType.StringType })
        ) { backStackEntry ->
            val paperId = backStackEntry.arguments?.getString("paperId")
            PaperViewer(navController = navController, paperId = paperId)
        }
    }
}
