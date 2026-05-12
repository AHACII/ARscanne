package com.example.ar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ar.ui.screens.*
import com.example.ar.ui.components.BottomMenu

val LightBg = Color(0xFFFFFFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                var userPhone by remember { mutableStateOf("") }

                Surface(modifier = Modifier.fillMaxSize(), color = LightBg) {
                    Scaffold(
                        bottomBar = {
                            val mainScreens = listOf("home", "catalogue", "projects", "profile")
                            if (currentRoute in mainScreens) {
                                BottomMenu(
                                    navController = navController,
                                    currentRoute = currentRoute ?: "home"
                                )
                            }
                        }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = "signin",
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            // --- Auth ---
                            composable("signin") {
                                SignInScreen(
                                    onGoToSignUp = { navController.navigate("signup") },
                                    onLoginSuccess = {
                                        navController.navigate("home") {
                                            popUpTo("signin") { inclusive = true }
                                        }
                                    }
                                )
                            }
                            composable("signup") {
                                SignUpScreen(
                                    onRegisterSuccess = { phone ->
                                        userPhone = phone
                                        navController.navigate("verification")
                                    },
                                    onBackToSignIn = { navController.popBackStack() }
                                )
                            }
                            composable("verification") {
                                VerificationScreen(
                                    phoneNumber = userPhone,
                                    onVerifySuccess = {
                                        navController.navigate("home") {
                                            popUpTo("signin") { inclusive = true }
                                        }
                                    },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            // --- Main Screens ---
                            composable("home") {
                                SmartHomeScreen(
                                    onNavigateToScanner = { navController.navigate("scanner/sofa.glb") },
                                    onNavigateToCatalogue = { navController.navigate("catalogue") },
                                    onNavigateToProfile = { navController.navigate("profile") },
                                    onNavigateToProjects = { navController.navigate("projects") }
                                )
                            }

                            composable("catalogue") {
                                CatalogueScreen(
                                    onBackClick = { navController.popBackStack() },
                                    onProductClick = { product ->
                                        // كنصيفطو سمية الموديل (تقدر تكون هي سمية المنتج + .glb)
                                        val modelName = product.name.lowercase().replace(" ", "_") + ".glb"
                                        navController.navigate("scanner/$modelName")
                                    }
                                )
                            }

                            composable("projects") {
                                ProjectsScreen(onBackClick = { navController.popBackStack() })
                            }

                            composable("profile") {
                                ProfileScreen(
                                    navController = navController, 
                                    onLogout = {
                                        navController.navigate("signin") {
                                            popUpTo("home") { inclusive = true }
                                        }
                                    }
                                )
                            }

                            // --- AR Screens ---
                            composable(
                                "scanner/{modelName}",
                                arguments = listOf(navArgument("modelName") { type = NavType.StringType })
                            ) { backStackEntry ->
                                val modelName = backStackEntry.arguments?.getString("modelName") ?: "sofa.glb"
                                ScannerARScreen(
                                    onScanSuccess = { navController.navigate("ar/$modelName") },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(
                                "ar/{modelName}",
                                arguments = listOf(navArgument("modelName") { type = NavType.StringType })
                            ) { backStackEntry ->
                                val modelName = backStackEntry.arguments?.getString("modelName") ?: "sofa.glb"
                                ARPlacementScreen(
                                    modelName = modelName,
                                    onNavigateHome = {
                                        navController.navigate("home") {
                                            popUpTo("home") { inclusive = true }
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
