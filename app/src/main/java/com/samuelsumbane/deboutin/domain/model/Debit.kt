package com.samuelsumbane.deboutin.domain.model

data class Debit(
    val debitId: Int,
    val type: DebitType,
    val personName: String,
    val amount: Double,
    val paidAmount: Double,
    val remainingAmount: Double,
    val createdAt: Long,
    val modifiedAt: Long,
)

enum class DebitType(val debitName: String) { In("in"), Out("out") }