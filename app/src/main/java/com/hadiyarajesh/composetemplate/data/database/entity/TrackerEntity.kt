package com.hadiyarajesh.composetemplate.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tracker_logs")
data class TrackerEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val type: TrackerType,
    val timestamp: Long,
    val amount: Double? = null,
    val paymentMode: PaymentMode? = null,
    val hourBlock: String? = null,
    val activity: String? = null
)

enum class TrackerType {
    TIME,
    MONEY
}

enum class PaymentMode {
    CASH,
    ONLINE
}
