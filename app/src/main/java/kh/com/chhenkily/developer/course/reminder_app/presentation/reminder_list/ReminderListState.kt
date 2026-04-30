package kh.com.chhenkily.developer.course.reminder_app.presentation.reminder_list

import kh.com.chhenkily.developer.course.reminder_app.domain.model.Reminder

data class ReminderListState(
    val reminders: List<Reminder> = emptyList(),
    val isLoading: Boolean = false
)