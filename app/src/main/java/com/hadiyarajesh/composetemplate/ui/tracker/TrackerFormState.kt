package com.hadiyarajesh.composetemplate.ui.tracker

import com.hadiyarajesh.composetemplate.data.database.entity.PaymentMode
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerType

internal data class TrackerFormState(
    val selectedType: TrackerType = TrackerType.MONEY,
    val amount: String = "",
    val paymentMode: PaymentMode = PaymentMode.CASH,
    val hourBlock: String = "",
    val activity: String = ""
)
