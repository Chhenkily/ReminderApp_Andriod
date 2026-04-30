package kh.com.chhenkily.developer.course.reminder_app.data.receiver

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import kh.com.chhenkily.developer.course.reminder_app.MainActivity
import kh.com.chhenkily.developer.course.reminder_app.R
import kh.com.chhenkily.developer.course.reminder_app.data.alarm.AlarmItem
import kh.com.chhenkily.developer.course.reminder_app.data.alarm.AndroidAlarmScheduler
import kh.com.chhenkily.developer.course.reminder_app.presentation.add_edit_reminder.RepeatType
import java.util.*

class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getIntExtra("EXTRA_ID", 0)
        val title = intent.getStringExtra("EXTRA_TITLE") ?: "Reminder"
        val description = intent.getStringExtra("EXTRA_DESC") ?: ""
        val triggerTime = intent.getLongExtra("EXTRA_TRIGGER", 0L)
        val repeatTypeName = intent.getStringExtra("EXTRA_REPEAT") ?: RepeatType.None.name
        val repeatType = RepeatType.valueOf(repeatTypeName)

        // Show Notification
        showNotification(context, id, title, description)

        // Handle Rescheduling
        if (repeatType != RepeatType.None) {
            val nextTriggerTime = calculateNextTrigger(triggerTime, repeatType)
            val scheduler = AndroidAlarmScheduler(context)
            scheduler.schedule(
                AlarmItem(id, title, description, nextTriggerTime, repeatType)
            )
        }
    }

    private fun showNotification(context: Context, id: Int, title: String, desc: String) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channelId = "reminder_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Reminders",
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }

        val activityIntent = Intent(context, MainActivity::class.java)
        val activityPendingIntent = PendingIntent.getActivity(
            context,
            id,
            activityIntent,
            PendingIntent.FLAG_IMMUTABLE
        )

        val snoozeIntent = Intent(context, SnoozeReceiver::class.java).apply {
            putExtra("EXTRA_ID", id)
            putExtra("EXTRA_TITLE", title)
            putExtra("EXTRA_DESC", desc)
        }
        val snoozePendingIntent = PendingIntent.getBroadcast(
            context,
            id + 1000, // Offset for unique ID
            snoozeIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle(title)
            .setContentText(desc)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(activityPendingIntent)
            .addAction(android.R.drawable.ic_menu_recent_history, "Snooze 10 min", snoozePendingIntent)
            .build()

        manager.notify(id, notification)
    }

    private fun calculateNextTrigger(currentTrigger: Long, type: RepeatType): Long {
        val calendar = Calendar.getInstance().apply { timeInMillis = currentTrigger }
        when (type) {
            RepeatType.Daily -> calendar.add(Calendar.DAY_OF_YEAR, 1)
            RepeatType.Weekly -> calendar.add(Calendar.WEEK_OF_YEAR, 1)
            RepeatType.Monthly -> calendar.add(Calendar.MONTH, 1)
            else -> return currentTrigger
        }
        return calendar.timeInMillis
    }
}