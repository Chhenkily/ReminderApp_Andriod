package kh.com.chhenkily.developer.course.reminder_app.di

import android.app.Application
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kh.com.chhenkily.developer.course.reminder_app.data.local.ReminderDatabase
import kh.com.chhenkily.developer.course.reminder_app.data.repository.ReminderRepositoryImpl
import kh.com.chhenkily.developer.course.reminder_app.domain.repository.ReminderRepository
import kh.com.chhenkily.developer.course.reminder_app.domain.use_case.AddReminder
import kh.com.chhenkily.developer.course.reminder_app.domain.use_case.DeleteReminder
import kh.com.chhenkily.developer.course.reminder_app.domain.use_case.GetReminders
import kh.com.chhenkily.developer.course.reminder_app.domain.use_case.ReminderUseCases
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideReminderDatabase(app: Application): ReminderDatabase {
        return Room.databaseBuilder(
            app,
            ReminderDatabase::class.java,
            ReminderDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideReminderRepository(db: ReminderDatabase): ReminderRepository {
        return ReminderRepositoryImpl(db.reminderDao)
    }

    @Provides
    @Singleton
    fun provideReminderUseCases(repository: ReminderRepository): ReminderUseCases {
        return ReminderUseCases(
            getReminders = GetReminders(repository),
            addReminder = AddReminder(repository),
            deleteReminder = DeleteReminder(repository)
        )
    }
}