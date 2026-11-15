package com.samuelsumbane.deboutin.domain.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.samuelsumbane.deboutin.domain.model.DebitType

@Entity(tableName = "debits")
data class Debit(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val type: DebitType,
    val currency: String,
    val debtor: String,
    val phoneNumber: String,
    val amount: Double,
    val paidAmount: Double,
    val remainingAmount: Double,
    val description: String,
    val createdAt: Long,
    val modifiedAt: Long,
)
