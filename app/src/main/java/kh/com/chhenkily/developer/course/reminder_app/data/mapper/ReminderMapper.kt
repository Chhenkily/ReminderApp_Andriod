package kh.com.chhenkily.developer.course.reminder_app.data.mapper

import kh.com.chhenkily.developer.course.reminder_app.data.local.entity.ReminderEntity
import kh.com.chhenkily.developer.course.reminder_app.domain.model.Reminder

fun ReminderEntity.toReminder(): Reminder {
    return Reminder(
        id = id,
        title = title,
        description = description,
        timestamp = timestamp,
        isCompleted = isCompleted
    )
}

fun Reminder.toReminderEntity(): ReminderEntity {
    return ReminderEntity(
        id = id,
        title = title,
        description = description,
        timestamp = timestamp,
        isCompleted = isCompleted
    )
}