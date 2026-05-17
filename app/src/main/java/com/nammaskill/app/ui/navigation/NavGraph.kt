package com.nammaskill.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.nammaskill.app.ui.screens.login.LoginScreen
import com.nammaskill.app.ui.screens.otplogin.OtpLoginScreen
import com.nammaskill.app.ui.screens.signup.SignupScreen
import com.nammaskill.app.ui.home.HomeScreen
import com.nammaskill.app.ui.courses.CoursesScreen
import com.nammaskill.app.ui.screens.splash.SplashScreen
import com.nammaskill.app.ui.screens.forgotpassword.ForgotPasswordScreen
import com.nammaskill.app.ui.screens.forgotpassword.ResetPasswordScreen
import com.nammaskill.app.ui.profile.ProfileScreen
import com.nammaskill.app.ui.course_details.CourseDetailsScreen
import com.nammaskill.app.ui.screens.map.CenterMapScreen
import com.nammaskill.app.ui.applications.ApplicationsScreen
import com.nammaskill.app.ui.applications.ApplicationDetailsScreen
import com.nammaskill.app.ui.apply.ApplyCourseScreen
import com.nammaskill.app.ui.interest.InterestPingScreen
import com.nammaskill.app.ui.course_batch.CourseBatchScreen
import com.nammaskill.app.ui.notification.NotificationScreen

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Home : Screen("home")
    object SavedCourses : Screen("saved_courses")
    object Courses : Screen("courses?category={category}") {
        fun createRoute(category: String? = null) = 
            if (category != null) "courses?category=$category" else "courses"
    }
    object CourseDetails : Screen("course_details/{id}") {
        fun createRoute(id: Int) = "course_details/$id"
    }
    object ApplyCourse : Screen("apply_course/{id}") {
        fun createRoute(id: Int) = "apply_course/$id"
    }
    object Applications : Screen("applications")
    object ApplicationDetails : Screen("application_details/{id}") {
        fun createRoute(id: Int) = "application_details/$id"
    }
    object Profile : Screen("profile")
    object CenterMap : Screen("center_map")
    object OtpLogin : Screen("otp_login")
    object ForgotPassword : Screen("forgot_password")
    object ResetPassword : Screen("reset_password/{email}") {
        fun createRoute(email: String) = "reset_password/$email"
    }
    object InterestPing : Screen("interest_ping")
    object CourseBatches : Screen("course_batches")
    object Notifications : Screen("notifications")
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToSignup = { navController.navigate(Screen.Signup.route) },
                onNavigateToForgotPassword = { navController.navigate(Screen.ForgotPassword.route) },
                onNavigateToOtpLogin = { navController.navigate(Screen.OtpLogin.route) }
            )
        }
        composable(Screen.OtpLogin.route) {
            OtpLoginScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToResetPassword = { email ->
                    navController.navigate(Screen.ResetPassword.createRoute(email))
                }
            )
        }
        composable(Screen.ResetPassword.route) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            ResetPasswordScreen(
                email = email,
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Signup.route) {
            SignupScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Signup.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToCourses = { navController.navigate(Screen.Courses.route) },
                onNavigateToApplications = { navController.navigate(Screen.Applications.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToMap = { navController.navigate(Screen.CenterMap.route) },
                onNavigateToSavedCourses = { navController.navigate(Screen.SavedCourses.route) },
                onCourseClick = { id -> navController.navigate(Screen.CourseDetails.createRoute(id.toInt())) },
                onCategoryClick = { category -> 
                    navController.navigate(Screen.Courses.createRoute(category))
                },
                onNavigateToInterestPing = { navController.navigate(Screen.InterestPing.route) },
                onNavigateToCourseBatches = { navController.navigate(Screen.CourseBatches.route) },
                onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) }
            )
        }
        composable(Screen.Notifications.route) {
            NotificationScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.CourseBatches.route) {
            CourseBatchScreen(
                onNavigateBack = { navController.popBackStack() },
                onInterestClick = { batch ->
                    // Navigate to interest ping or handle directly
                    navController.navigate(Screen.InterestPing.route)
                }
            )
        }
        composable(Screen.InterestPing.route) {
            InterestPingScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.SavedCourses.route) {
            CoursesScreen(
                isSavedOnly = true,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToApplications = { navController.navigate(Screen.Applications.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onCourseClick = { id -> navController.navigate(Screen.CourseDetails.createRoute(id)) }
            )
        }
        composable(
            route = Screen.Courses.route,
            arguments = listOf(
                androidx.navigation.navArgument("category") {
                    type = androidx.navigation.NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            CoursesScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToApplications = { navController.navigate(Screen.Applications.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onCourseClick = { id -> navController.navigate(Screen.CourseDetails.createRoute(id)) }
            )
        }
        composable(Screen.Applications.route) {
            ApplicationsScreen(
                onNavigateToDetails = { id -> navController.navigate(Screen.ApplicationDetails.createRoute(id)) },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToCourses = { navController.navigate(Screen.Courses.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }
        composable(Screen.ApplicationDetails.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
            ApplicationDetailsScreen(
                applicationId = id,
                onNavigateBack = { navController.popBackStack() },
                onViewCourseDetails = { courseId -> navController.navigate(Screen.CourseDetails.createRoute(courseId)) }
            )
        }
        composable(Screen.CourseDetails.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
            CourseDetailsScreen(
                courseId = id,
                onNavigateBack = { navController.popBackStack() },
                onApplyClick = { navController.navigate(Screen.ApplyCourse.createRoute(id)) }
            )
        }
        composable(Screen.ApplyCourse.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
            ApplyCourseScreen(
                courseId = id,
                onNavigateBack = { navController.popBackStack() },
                onApplicationSuccess = {
                    navController.navigate(Screen.Applications.route) {
                        popUpTo(Screen.Home.route)
                    }
                }
            )
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToCourses = { navController.navigate(Screen.Courses.route) },
                onNavigateToApplications = { navController.navigate(Screen.Applications.route) },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.CenterMap.route) {
            CenterMapScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
