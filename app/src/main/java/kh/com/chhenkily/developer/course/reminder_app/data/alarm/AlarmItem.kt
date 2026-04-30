package kh.com.chhenkily.developer.course.reminder_app.data.alarm

import kh.com.chhenkily.developer.course.reminder_app.presentation.add_edit_reminder.RepeatType

data class AlarmItem(
    val id: Int,
    val title: String,
    val description: String,
    val triggerTime: Long,
    val repeatType: RepeatType
)