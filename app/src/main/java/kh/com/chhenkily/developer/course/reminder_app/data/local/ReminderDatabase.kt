package kh.com.chhenkily.developer.course.reminder_app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import kh.com.chhenkily.developer.course.reminder_app.data.local.entity.ReminderEntity

@Database(
    entities = [ReminderEntity::class],
    version = 1
)
abstract class ReminderDatabase : RoomDatabase() {
    abstract val reminderDao: ReminderDao

    companion object {
        const val DATABASE_NAME = "reminder_db"
    }
}