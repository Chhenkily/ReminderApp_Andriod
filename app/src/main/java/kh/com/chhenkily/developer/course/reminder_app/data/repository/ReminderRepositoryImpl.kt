package kh.com.chhenkily.developer.course.reminder_app.data.repository

import kh.com.chhenkily.developer.course.reminder_app.data.local.ReminderDao
import kh.com.chhenkily.developer.course.reminder_app.data.mapper.toReminder
import kh.com.chhenkily.developer.course.reminder_app.data.mapper.toReminderEntity
import kh.com.chhenkily.developer.course.reminder_app.domain.model.Reminder
import kh.com.chhenkily.developer.course.reminder_app.domain.repository.ReminderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ReminderRepositoryImpl(
    private val dao: ReminderDao
) : ReminderRepository {

    override fun getReminders(): Flow<List<Reminder>> {
        return dao.getReminders().map { entities ->
            entities.map { it.toReminder() }
        }
    }

    override suspend fun getReminderById(id: Int): Reminder? {
        return dao.getReminderById(id)?.toReminder()
    }

    override suspend fun insertReminder(reminder: Reminder) {
        dao.insertReminder(reminder.toReminderEntity())
    }

    override suspend fun deleteReminder(reminder: Reminder) {
        dao.deleteReminder(reminder.toReminderEntity())
    }
}