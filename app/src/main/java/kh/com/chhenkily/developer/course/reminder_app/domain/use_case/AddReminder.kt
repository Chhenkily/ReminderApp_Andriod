package kh.com.chhenkily.developer.course.reminder_app.domain.use_case

import kh.com.chhenkily.developer.course.reminder_app.domain.model.Reminder
import kh.com.chhenkily.developer.course.reminder_app.domain.repository.ReminderRepository

class AddReminder(
    private val repository: ReminderRepository
) {
    suspend operator fun invoke(reminder: Reminder) {
        repository.insertReminder(reminder)
    }
}