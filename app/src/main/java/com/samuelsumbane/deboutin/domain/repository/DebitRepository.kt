package com.samuelsumbane.deboutin.domain.repository

import com.samuelsumbane.deboutin.domain.model.Debit
import kotlinx.coroutines.flow.Flow

interface DebitRepository {
    fun getDebits(): Flow<List<Debit>>
    suspend fun addDebit(debit: Debit)
    suspend fun changePaidAmount(debitId: Int, newAmount: Double)
    suspend fun deleteDebit(debitId: Int)
}