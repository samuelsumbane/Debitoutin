package com.samuelsumbane.deboutin.data.repository

import com.samuelsumbane.deboutin.domain.model.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.repository.DebitRepository

class DebitRepositoryImpl : DebitRepository {
    val allDebits = mutableListOf(
        Debit(1, DebitType.In, "Alfredo", 23.0, 10.0, 13.0, 0L, 0L),
        Debit(2, DebitType.Out, "Wayne", 52.0, 10.0, 43.0, 0L, 0L)
    )

    override fun getDebits(): List<Debit> {
        return allDebits.toList()
    }

    override suspend fun addDebit(debit: Debit) {
        allDebits.add(Debit(allDebits.last().debitId + 1, debit.type, debit.personName, debit.amount, debit.paidAmount, debit.remainingAmount, debit.createdAt, debit.modifiedAt))
    }

    override suspend fun changePaidAmount(debitId: Int, newAmount: Double) {
        allDebits.first { it.debitId == debitId }.copy(paidAmount = newAmount)
    }

    override suspend fun deleteDebit(debitId: Int) {
        val debit = allDebits.find { it.debitId == debitId } ?: return
        allDebits.remove(debit)
    }
}