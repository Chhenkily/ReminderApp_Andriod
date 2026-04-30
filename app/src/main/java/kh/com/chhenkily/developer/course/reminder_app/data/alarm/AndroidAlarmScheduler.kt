package kh.com.chhenkily.developer.course.reminder_app.data.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import kh.com.chhenkily.developer.course.reminder_app.data.receiver.ReminderReceiver

class AndroidAlarmScheduler(
    private val context: Context
) {
    private val alarmManager = context.getSystemService(AlarmManager::class.java)

    fun schedule(item: AlarmItem) {
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra("EXTRA_ID", item.id)
            putExtra("EXTRA_TITLE", item.title)
            putExtra("EXTRA_DESC", item.description)
            putExtra("EXTRA_TRIGGER", item.triggerTime)
            putExtra("EXTRA_REPEAT", item.repeatType.name)
        }

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            item.triggerTime,
            PendingIntent.getBroadcast(
                context,
                item.id,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        )
    }

    fun cancel(item: AlarmItem) {
        alarmManager.cancel(
            PendingIntent.getBroadcast(
                context,
                item.id,
                Intent(context, ReminderReceiver::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        )
    }
}