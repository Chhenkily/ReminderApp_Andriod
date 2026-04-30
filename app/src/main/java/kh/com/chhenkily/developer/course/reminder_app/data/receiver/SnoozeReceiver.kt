package kh.com.chhenkily.developer.course.reminder_app.data.receiver

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import kh.com.chhenkily.developer.course.reminder_app.data.alarm.AlarmItem
import kh.com.chhenkily.developer.course.reminder_app.data.alarm.AndroidAlarmScheduler
import kh.com.chhenkily.developer.course.reminder_app.presentation.add_edit_reminder.RepeatType

class SnoozeReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getIntExtra("EXTRA_ID", 0)
        val title = intent.getStringExtra("EXTRA_TITLE") ?: "Reminder"
        val description = intent.getStringExtra("EXTRA_DESC") ?: ""

        // Cancel current notification
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.cancel(id)

        // Reschedule for 10 minutes later
        val scheduler = AndroidAlarmScheduler(context)
        val triggerTime = System.currentTimeMillis() + (10 * 60 * 1000)
        
        scheduler.schedule(
            AlarmItem(id, title, description, triggerTime, RepeatType.None)
        )
    }
}