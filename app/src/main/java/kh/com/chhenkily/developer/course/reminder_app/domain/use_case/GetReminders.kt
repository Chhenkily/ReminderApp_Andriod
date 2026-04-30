package kh.com.chhenkily.developer.course.reminder_app.domain.use_case

import kh.com.chhenkily.developer.course.reminder_app.domain.model.Reminder
import kh.com.chhenkily.developer.course.reminder_app.domain.repository.ReminderRepository
import kotlinx.coroutines.flow.Flow

class GetReminders(
    private val repository: ReminderRepository
) {
    operator fun invoke(): Flow<List<Reminder>> {
        return repository.getReminders()
    }
}