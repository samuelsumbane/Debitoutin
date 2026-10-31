package com.samuelsumbane.deboutin.data.repository

import com.samuelsumbane.deboutin.data.dao.DebitDao
import com.samuelsumbane.deboutin.domain.entities.Debit
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import kotlinx.coroutines.flow.Flow

class DebitRepositoryImpl(
    private val dao: DebitDao
) : DebitRepository {

    override fun getDebits(): Flow<List<Debit>> = dao.getAll()


    override suspend fun addDebit(debit: Debit) {
        dao.insert(debit)
    }

    override suspend fun changePaidAmount(id: Int, paidAmount: Double, remainingAmount: Double) {
        dao.update(id, paidAmount, remainingAmount = remainingAmount,  modifiedAt = System.currentTimeMillis())
    }

    override suspend fun deleteDebit(debit: Debit) {
        dao.delete(debit)
    }
}