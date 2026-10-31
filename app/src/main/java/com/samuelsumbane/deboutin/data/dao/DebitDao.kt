package com.samuelsumbane.deboutin.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.samuelsumbane.deboutin.domain.entities.Debit
import kotlinx.coroutines.flow.Flow

@Dao
interface DebitDao {
    @Query("SELECT * FROM debits")
    fun getAll(): Flow<List<Debit>>

    @Insert
    suspend fun insert(debit: Debit)

    @Query("""
        UPDATE Debits SET paidAmount = :paidAmount, remainingAmount = :remainingAmount, modifiedAt = :modifiedAt
        WHERE id = :id
    """)
    suspend fun update(id: Int, paidAmount: Double, remainingAmount: Double, modifiedAt: Long)

    @Delete
    suspend fun delete(debit: Debit)
}