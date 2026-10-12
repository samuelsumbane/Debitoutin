package com.samuelsumbane.deboutin.domain.repository

import com.samuelsumbane.deboutin.domain.model.Debit

interface DebitRepository {
    fun getDebits(): List<Debit>
    suspend fun addDebit(debit: Debit)
    suspend fun changePaidAmount(debitId: Int, newAmount: Double)
    suspend fun deleteDebit(debitId: Int)
}