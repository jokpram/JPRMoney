package com.joko.financeapp.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    val type: TransactionType, // "INCOME" atau "EXPENSE"
    val categoryId: Long,
    val note: String = "",
    val date: Long = System.currentTimeMillis() // timestamp
)

enum class TransactionType {
    INCOME, EXPENSE
}