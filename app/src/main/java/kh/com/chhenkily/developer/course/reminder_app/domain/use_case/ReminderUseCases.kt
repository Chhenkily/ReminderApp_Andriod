package kh.com.chhenkily.developer.course.reminder_app.domain.use_case

data class ReminderUseCases(
    val getReminders: GetReminders,
    val addReminder: AddReminder,
    val deleteReminder: DeleteReminder
)