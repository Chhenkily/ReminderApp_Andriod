package kh.com.chhenkily.developer.course.reminder_app.presentation.reminder_list

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kh.com.chhenkily.developer.course.reminder_app.domain.use_case.ReminderUseCases
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class ReminderListViewModel @Inject constructor(
    private val reminderUseCases: ReminderUseCases
) : ViewModel() {

    private val _state = mutableStateOf(ReminderListState())
    val state: State<ReminderListState> = _state

    init {
        getReminders()
    }

    private fun getReminders() {
        reminderUseCases.getReminders()
            .onEach { reminders ->
                _state.value = state.value.copy(
                    reminders = reminders
                )
            }
            .launchIn(viewModelScope)
    }
}