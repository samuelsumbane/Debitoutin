package com.samuelsumbane.deboutin.data

import com.samuelsumbane.deboutin.domain.model.DebitType

enum class DebitTab(
    val debitType: DebitType,
    val tabIndex: Int
) {
    All(DebitType.In, 0),
    InDebits(DebitType.In, 1),
    OutDebits(DebitType.Out, 2)
}