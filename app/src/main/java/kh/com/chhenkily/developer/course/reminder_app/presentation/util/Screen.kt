package kh.com.chhenkily.developer.course.reminder_app.presentation.util

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object ReminderList : Screen("reminder_list")
    object AddEditReminder : Screen("add_edit_reminder")
    object Calendar : Screen("calendar")
    object Category : Screen("category")
    object Settings : Screen("settings")
    object EditProfile : Screen("edit_profile")
    object PrivacyPolicy : Screen("privacy_policy")
    object About : Screen("about")
    object Statistics : Screen("statistics")
    object Search : Screen("search")
    object Focus : Screen("focus")
}