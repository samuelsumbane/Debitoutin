package com.samuelsumbane.deboutin.domain.repository

import com.samuelsumbane.deboutin.domain.entities.Debit
import kotlinx.coroutines.flow.Flow

interface DebitRepository {
    fun getDebits(): Flow<List<Debit>>
    suspend fun addDebit(debit: Debit)
    suspend fun changePaidAmount(id: Int, painAmount: Double, remainingAmount: Double)
    suspend fun deleteDebit(debit: Debit)
}