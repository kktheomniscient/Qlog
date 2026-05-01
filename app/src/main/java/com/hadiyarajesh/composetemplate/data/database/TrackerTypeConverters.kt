package com.hadiyarajesh.composetemplate.data.database

import androidx.room.TypeConverter
import com.hadiyarajesh.composetemplate.data.database.entity.PaymentMode
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerType

class TrackerTypeConverters {
    @TypeConverter
    fun fromTrackerType(type: TrackerType?): String? = type?.name

    @TypeConverter
    fun toTrackerType(value: String?): TrackerType? = value?.let(TrackerType::valueOf)

    @TypeConverter
    fun fromPaymentMode(mode: PaymentMode?): String? = mode?.name

    @TypeConverter
    fun toPaymentMode(value: String?): PaymentMode? = value?.let(PaymentMode::valueOf)
}
