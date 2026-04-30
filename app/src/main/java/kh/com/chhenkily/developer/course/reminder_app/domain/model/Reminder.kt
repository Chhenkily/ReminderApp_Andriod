package kh.com.chhenkily.developer.course.reminder_app.domain.model

data class Reminder(
    val id: Int? = null,
    val title: String,
    val description: String,
    val timestamp: Long,
    val isCompleted: Boolean = false
)