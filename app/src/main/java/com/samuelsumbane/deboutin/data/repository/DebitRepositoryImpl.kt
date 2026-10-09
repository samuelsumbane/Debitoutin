package com.samuelsumbane.deboutin.data.repository

import com.samuelsumbane.deboutin.domain.model.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.repository.DebitRepository

class DebitRepositoryImpl : DebitRepository {
    var debits = mutableListOf(
        Debit(1, DebitType.In, "", 23.0, 10.0, 13.0, 0L, 0L),
        Debit(2, DebitType.Out, "", 23.0, 10.0, 13.0, 0L, 0L)
    )

    override fun getDebits(): List<Debit> = debits

    override suspend fun addDebit(debit: Debit) {
        debits.add(Debit(debits.last().debitId + 1, debit.type, debit.personName, debit.amount, debit.paidAmount, debit.remainingAmount, debit.createdAt, debit.modifiedAt))
    }

    override suspend fun changePaidAmount(debitId: Int, newAmount: Double) {
        debits.first { it.debitId == debitId }.copy(paidAmount = newAmount)
    }

    override suspend fun deleteDebit(debit: Debit) {
        debits.remove(debit)
    }
}