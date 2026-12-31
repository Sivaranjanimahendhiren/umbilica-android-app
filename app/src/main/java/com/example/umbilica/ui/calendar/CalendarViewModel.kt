package com.example.umbilica.ui.calendar

import androidx.lifecycle.ViewModel
import com.example.umbilica.data.model.BumpieEntry
import com.example.umbilica.data.model.CalendarEvent
import com.example.umbilica.data.model.CalendarEventType
import com.example.umbilica.data.model.MaternalProfile
import com.example.umbilica.data.model.SymptomCategory
import com.example.umbilica.data.model.SymptomLog
import com.example.umbilica.data.repository.RepositoryProvider
import com.example.umbilica.data.repository.UmbilicaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

enum class LogDialogType {
    NOTE, SYMPTOM, BUMPIE, NEW_EVENT
}

class CalendarViewModel(
    private val repository: UmbilicaRepository = RepositoryProvider.repository
) : ViewModel() {

    val maternalProfile: StateFlow<MaternalProfile> = repository.maternalProfile
    val calendarEvents: StateFlow<List<CalendarEvent>> = repository.calendarEvents

    private val _selectedDate = MutableStateFlow("2025-02-20")
    val selectedDate: StateFlow<String> = _selectedDate.asStateFlow()

    private val _selectedMonth = MutableStateFlow("Feb 2025")
    val selectedMonth: StateFlow<String> = _selectedMonth.asStateFlow()

    private val _isLogMenuExpanded = MutableStateFlow(false)
    val isLogMenuExpanded: StateFlow<Boolean> = _isLogMenuExpanded.asStateFlow()

    private val _activeLogDialog = MutableStateFlow<LogDialogType?>(null)
    val activeLogDialog: StateFlow<LogDialogType?> = _activeLogDialog.asStateFlow()

    fun selectDate(date: String) {
        _selectedDate.value = date
    }

    fun toggleLogMenu() {
        _isLogMenuExpanded.update { !it }
    }

    fun closeLogMenu() {
        _isLogMenuExpanded.value = false
    }

    fun openLogDialog(dialogType: LogDialogType) {
        _activeLogDialog.value = dialogType
        _isLogMenuExpanded.value = false
    }

    fun closeLogDialog() {
        _activeLogDialog.value = null
    }

    fun addEvent(title: String, description: String, eventType: CalendarEventType) {
        val weekNum = maternalProfile.value.gestationalAgeWeeks
        val newEvent = CalendarEvent(
            id = "cal_${UUID.randomUUID().toString().take(6)}",
            date = _selectedDate.value,
            weekNumber = weekNum,
            title = title,
            description = description,
            type = eventType,
            categoryBadge = "${weekNum}-week ${eventType.name.lowercase()}",
            timestamp = "Just now"
        )
        repository.addCalendarEvent(newEvent)

        // Also update corresponding repository logs if applicable
        when (eventType) {
            CalendarEventType.BUMPIE -> {
                repository.addBumpie(
                    BumpieEntry(
                        id = "b_${UUID.randomUUID().toString().take(6)}",
                        date = _selectedDate.value,
                        gestationalWeek = weekNum,
                        note = title
                    )
                )
            }
            CalendarEventType.SYMPTOM -> {
                repository.addSymptomLog(
                    SymptomLog(
                        id = "s_${UUID.randomUUID().toString().take(6)}",
                        timestamp = _selectedDate.value,
                        symptomName = title,
                        severity = 3,
                        category = SymptomCategory.GENERAL,
                        notes = description
                    )
                )
            }
            else -> {}
        }

        closeLogDialog()
    }
}
