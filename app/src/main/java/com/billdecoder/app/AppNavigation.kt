package com.billdecoder.app

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.billdecoder.app.ui.presentation.DisputesScreen.DisputesScreen
import com.billdecoder.app.ui.presentation.HomeScreen.HomeScreen
import com.billdecoder.app.ui.presentation.MyBallsScreen.BillsScreen
import com.billdecoder.app.ui.presentation.ProfileScreen.ProfileScreen.ProfileScreen
import com.billdecoder.app.ui.presentation.ResultScreen.ResultScreen
import com.billdecoder.app.ui.presentation.ScanScreen.ScanScreen
import com.billdecoder.app.ui.presentation.SplashScreenRegistaration.WelcomeScreen

object AppRouts {

    const val WELCOME = "welcome"

    const val HOME = "home"

    const val BILLS = "bills"

    const val DISPUTES = "disputes"

    const val PROFILE = "profile"

    const val SCAN = "scan"

    const val BillResult = "billResult/{billId}"

    fun billResult(billId: String) = "billResult/$billId"

}

@Composable
fun AppNavigation() {
    var navController = rememberNavController()

    val startDestination = AppRouts.WELCOME

    NavHost(

        navController = navController,
        startDestination = startDestination

    ) {

        composable(AppRouts.WELCOME) {
            WelcomeScreen(
                onContinue = {
                    navController.navigate(AppRouts.HOME)
                }
            )
        }

        composable(AppRouts.HOME) {
            HomeScreen(
                onScanBill = {
                    navController.navigate(AppRouts.SCAN)
                },

                onOpenBills = {
                    navController.navigate(AppRouts.BILLS)
                },

                onOpenDisputes = {
                    navController.navigate(AppRouts.DISPUTES)
                },

                onOpenProfile = {
                    navController.navigate(AppRouts.PROFILE)
                },

                onBillClick = { billId ->
                    navController.navigate(AppRouts.billResult(billId))
                }
            )
        }

        composable(AppRouts.BILLS) {
            BillsScreen(
                onBack = {
                    navController.popBackStack()
                },

                onBillClick = { billId ->
                    navController.navigate(AppRouts.billResult(billId))
                },

                onOpenHome = {
                    navController.navigate(AppRouts.HOME) {
                        popUpTo(AppRouts.BILLS) { inclusive = true }
                    }
                },

                onOpenDisputes = {
                    navController.navigate(AppRouts.DISPUTES)
                },

                onOpenProfile = {
                    navController.navigate(AppRouts.PROFILE)
                }
            )
        }

        composable(AppRouts.DISPUTES) {
            DisputesScreen(
                onBack = {
                    navController.popBackStack()
                },

                onOpenHome = {
                    navController.navigate(AppRouts.HOME)
                },

                onOpenBills = {
                    navController.navigate(AppRouts.BILLS)
                },

                onOpenProfile = {
                    navController.navigate(AppRouts.PROFILE)
                }
            )
        }

        composable(AppRouts.PROFILE) {
            ProfileScreen(
                onBack = {
                    navController.popBackStack()
                },

                onOpenHome = {
                    navController.navigate(AppRouts.HOME)
                },

                onOpenBills = {
                    navController.navigate(AppRouts.BILLS)
                },

                onOpenDisputes = {
                    navController.navigate(AppRouts.DISPUTES)
                }
            )
        }

        composable(AppRouts.SCAN) {
            ScanScreen(
                onBack = {
                    navController.popBackStack()
                },

                onBillAnalyzed = { billId ->
                    navController.navigate(AppRouts.billResult(billId)) {
                        popUpTo(AppRouts.SCAN) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = AppRouts.BillResult,
            arguments = listOf(navArgument("billId") { type = NavType.StringType })
        ) { backStackEntry ->
            val billId = backStackEntry.arguments?.getString("billId") ?: ""

            ResultScreen(
                billId = billId,
                onBack = {
                    navController.popBackStack()
                },
                onOpenHome = {
                    navController.navigate(AppRouts.HOME) {
                        popUpTo(AppRouts.HOME) { inclusive = true }
                    }
                },
                onOpenBills = {
                    navController.navigate(AppRouts.BILLS)
                },
                onOpenDisputes = {
                    navController.navigate(AppRouts.DISPUTES)
                },
                onOpenProfile = {
                    navController.navigate(AppRouts.PROFILE)
                }
            )
        }

    }
}
