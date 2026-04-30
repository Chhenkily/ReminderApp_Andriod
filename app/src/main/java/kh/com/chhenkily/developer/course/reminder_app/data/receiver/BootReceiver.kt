package kh.com.chhenkily.developer.course.reminder_app.data.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import dagger.hilt.android.AndroidEntryPoint
import kh.com.chhenkily.developer.course.reminder_app.data.alarm.AlarmItem
import kh.com.chhenkily.developer.course.reminder_app.data.alarm.AndroidAlarmScheduler
import kh.com.chhenkily.developer.course.reminder_app.domain.repository.ReminderRepository
import kh.com.chhenkily.developer.course.reminder_app.presentation.add_edit_reminder.RepeatType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class BootReceiver : BroadcastReceiver() {

    @Inject
    lateinit var repository: ReminderRepository

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val scheduler = AndroidAlarmScheduler(context)
            val scope = CoroutineScope(Dispatchers.IO)

            scope.launch {
                val reminders = repository.getReminders().first()
                reminders.forEach { reminder ->
                    if (!reminder.isCompleted && reminder.timestamp > System.currentTimeMillis()) {
                        scheduler.schedule(
                            AlarmItem(
                                id = reminder.id ?: 0,
                                title = reminder.title,
                                description = reminder.description,
                                triggerTime = reminder.timestamp,
                                repeatType = RepeatType.None // Defaulting to None for boot reschedule, update if domain model has repeatType
                            )
                        )
                    }
                }
            }
        }
    }
}