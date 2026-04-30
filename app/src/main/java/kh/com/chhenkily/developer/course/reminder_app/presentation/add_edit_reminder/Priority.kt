package kh.com.chhenkily.developer.course.reminder_app.presentation.add_edit_reminder

import androidx.compose.ui.graphics.Color

enum class Priority(val label: String, val color: Color) {
    Low("Low", Color(0xFF4CAF50)),
    Medium("Medium", Color(0xFFFF9800)),
    High("High", Color(0xFFF44336))
}
