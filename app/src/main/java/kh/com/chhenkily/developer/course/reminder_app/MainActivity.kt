package kh.com.chhenkily.developer.course.reminder_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import dagger.hilt.android.AndroidEntryPoint
import kh.com.chhenkily.developer.course.reminder_app.presentation.about.AboutAppScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.add_edit_reminder.AddEditReminderScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.auth.LoginScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.auth.RegisterScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.calendar.CalendarScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.category.CategoryScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.focus.FocusScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.onboarding.OnboardingScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.privacy.PrivacyPolicyScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.profile.EditProfileScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.reminder_list.ReminderHomeScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.search.SearchScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.settings.SettingsScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.statistics.StatisticsScreen
import kh.com.chhenkily.developer.course.reminder_app.presentation.theme.ThemeViewModel
import kh.com.chhenkily.developer.course.reminder_app.presentation.util.Screen
import kh.com.chhenkily.developer.course.reminder_app.ui.theme.Reminder_AppTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    private val themeViewModel: ThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val isDarkMode = themeViewModel.isDarkMode.value
            
            Reminder_AppTheme(darkTheme = isDarkMode) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Onboarding.route
                    ) {
                        composable(route = Screen.Onboarding.route) {
                            OnboardingScreen(navController = navController)
                        }
                        composable(route = Screen.Login.route) {
                            LoginScreen(navController = navController)
                        }
                        composable(route = Screen.Register.route) {
                            RegisterScreen(navController = navController)
                        }
                        composable(route = Screen.ReminderList.route) {
                            ReminderHomeScreen(navController = navController)
                        }
                        composable(
                            route = Screen.AddEditReminder.route + "?reminderId={reminderId}",
                            arguments = listOf(
                                navArgument("reminderId") {
                                    type = NavType.IntType
                                    defaultValue = -1
                                }
                            )
                        ) {
                            val reminderId = it.arguments?.getInt("reminderId") ?: -1
                            AddEditReminderScreen(
                                navController = navController,
                                reminderId = if (reminderId != -1) reminderId else null
                            )
                        }
                        composable(route = Screen.Calendar.route) {
                            CalendarScreen(navController = navController)
                        }
                        composable(route = Screen.Category.route) {
                            CategoryScreen(navController = navController)
                        }
                        composable(route = Screen.Settings.route) {
                            SettingsScreen(navController = navController, themeViewModel = themeViewModel)
                        }
                        composable(route = Screen.EditProfile.route) {
                            EditProfileScreen(navController = navController)
                        }
                        composable(route = Screen.PrivacyPolicy.route) {
                            PrivacyPolicyScreen(navController = navController)
                        }
                        composable(route = Screen.About.route) {
                            AboutAppScreen(navController = navController)
                        }
                        composable(route = Screen.Statistics.route) {
                            StatisticsScreen(navController = navController)
                        }
                        composable(route = Screen.Focus.route) {
                            FocusScreen(navController = navController)
                        }
                        composable(route = Screen.Search.route) {
                            SearchScreen(navController = navController)
                        }
                    }
                }
            }
        }
    }
}
