package com.samuelsumbane.deboutin.data.repository

import com.samuelsumbane.deboutin.domain.model.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList

class DebitRepositoryImpl : DebitRepository {
    var allDebits = listOf(
        Debit(1, DebitType.In, "Alfredo", 23.0, 10.0, 13.0, 0L, 0L),
        Debit(2, DebitType.Out, "Wayne", 52.0, 10.0, 43.0, 0L, 0L)
    )

    override fun getDebits(): Flow<List<Debit>> {
//        return flowOf(emitallDebits.toList())
        return flow { emit(allDebits.toList())}
    }

    override suspend fun addDebit(debit: Debit) {
        allDebits += Debit(allDebits.last().debitId + 1, debit.type, debit.personName, debit.amount, debit.paidAmount, debit.remainingAmount, debit.createdAt, debit.modifiedAt)
    }

    override suspend fun changePaidAmount(debitId: Int, newAmount: Double) {
        allDebits.first { it.debitId == debitId }.copy(paidAmount = newAmount)
    }

    override suspend fun deleteDebit(debitId: Int) {
        val debit = allDebits.find { it.debitId == debitId } ?: return
        allDebits -= debit
    }
}