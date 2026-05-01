package com.hadiyarajesh.composetemplate.ui.tracker

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hadiyarajesh.composetemplate.data.database.entity.PaymentMode
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerEntity
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerType
import com.hadiyarajesh.composetemplate.data.repository.TrackerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.util.LinkedHashMap
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
internal class TrackerViewModel @Inject constructor(
    private val trackerRepository: TrackerRepository
) : ViewModel() {
    private val _formState = MutableStateFlow(TrackerFormState())
    val formState: StateFlow<TrackerFormState> = _formState.asStateFlow()

    private val zoneId: ZoneId = ZoneId.systemDefault()

    val groupedLogs: StateFlow<LinkedHashMap<LocalDate, List<TrackerEntity>>> =
        trackerRepository
            .getAllLogs()
            .map { logs -> groupByDay(logs) }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                LinkedHashMap()
            )

    fun setSelectedType(type: TrackerType) {
        val current = _formState.value
        var updated = current.copy(selectedType = type)
        if (type == TrackerType.TIME && updated.hourBlock.isBlank()) {
            updated = updated.copy(hourBlock = getPreviousHourBlock())
        }
        _formState.value = updated
    }

    fun setAmount(amount: String) {
        _formState.value = _formState.value.copy(amount = amount)
    }

    fun setPaymentMode(mode: PaymentMode) {
        _formState.value = _formState.value.copy(paymentMode = mode)
    }

    fun setHourBlock(hourBlock: String) {
        _formState.value = _formState.value.copy(hourBlock = hourBlock)
    }

    fun setActivity(activity: String) {
        _formState.value = _formState.value.copy(activity = activity)
    }

    fun saveEntry(): Boolean {
        val state = _formState.value
        val timestamp = System.currentTimeMillis()
        val log = when (state.selectedType) {
            TrackerType.MONEY -> {
                val amountValue = state.amount.trim().toDoubleOrNull() ?: return false
                TrackerEntity(
                    type = TrackerType.MONEY,
                    timestamp = timestamp,
                    amount = amountValue,
                    paymentMode = state.paymentMode
                )
            }
            TrackerType.TIME -> {
                if (state.hourBlock.isBlank() && state.activity.isBlank()) return false
                TrackerEntity(
                    type = TrackerType.TIME,
                    timestamp = timestamp,
                    hourBlock = state.hourBlock.ifBlank { null },
                    activity = state.activity.ifBlank { null }
                )
            }
        }

        viewModelScope.launch {
            trackerRepository.insertLog(log)
        }

        val defaultHourBlock = if (state.selectedType == TrackerType.TIME) {
            getPreviousHourBlock()
        } else {
            ""
        }
        _formState.value = TrackerFormState(
            selectedType = state.selectedType,
            hourBlock = defaultHourBlock
        )
        return true
    }

    fun clearHistory() {
        viewModelScope.launch {
            trackerRepository.deleteAllLogs()
        }
    }

    private fun getPreviousHourBlock(): String {
        val now = LocalTime.now(zoneId)
        val endHour = now.hour
        val startHour = if (endHour == 0) 23 else endHour - 1
        return formatHourBlock(startHour, endHour)
    }

    private fun formatHourBlock(startHour: Int, endHour: Int): String {
        val startLabel = String.format(Locale.getDefault(), "%02d:00", startHour)
        val endLabel = String.format(Locale.getDefault(), "%02d:00", endHour)
        return "$startLabel - $endLabel"
    }

    private fun groupByDay(logs: List<TrackerEntity>): LinkedHashMap<LocalDate, List<TrackerEntity>> {
        if (logs.isEmpty()) return LinkedHashMap()

        val grouped = logs.groupBy { log ->
            Instant.ofEpochMilli(log.timestamp).atZone(zoneId).toLocalDate()
        }

        val sortedKeys = grouped.keys.sortedDescending()
        val result = LinkedHashMap<LocalDate, List<TrackerEntity>>(grouped.size)
        for (key in sortedKeys) {
            result[key] = grouped[key].orEmpty()
        }
        return result
    }
}
