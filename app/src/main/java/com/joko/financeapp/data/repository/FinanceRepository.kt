package com.joko.financeapp.data.repository

import com.joko.financeapp.data.dao.CategoryDao
import com.joko.financeapp.data.dao.TransactionDao
import com.joko.financeapp.data.entities.Category
import com.joko.financeapp.data.entities.Transaction
import com.joko.financeapp.data.entities.TransactionType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class FinanceRepository(
    private val transactionDao: TransactionDao,
    private val categoryDao: CategoryDao
) {

    // Transactions
    fun getAllTransactions(): Flow<List<Transaction>> = transactionDao.getAllTransactions()

    suspend fun insertTransaction(transaction: Transaction): Long =
        transactionDao.insert(transaction)

    suspend fun updateTransaction(transaction: Transaction): Int =
        transactionDao.update(transaction)

    suspend fun deleteTransaction(transaction: Transaction): Int =
        transactionDao.delete(transaction)

    suspend fun getTransactionById(id: Long): Transaction? =
        transactionDao.getTransactionById(id)

    fun getTotalIncome(): Flow<Double> =
        transactionDao.getTotalByType(TransactionType.INCOME).map { it ?: 0.0 }

    fun getTotalExpense(): Flow<Double> =
        transactionDao.getTotalByType(TransactionType.EXPENSE).map { it ?: 0.0 }

    fun getBalance(): Flow<Double> =
        combine(getTotalIncome(), getTotalExpense()) { income, expense ->
            income - expense
        }

    fun getTransactionsBetweenDates(startDate: Long, endDate: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsBetweenDates(startDate, endDate)

    fun searchTransactions(query: String): Flow<List<Transaction>> =
        transactionDao.searchTransactions(query)

    fun getTransactionCount(): Flow<Int> = transactionDao.getTransactionCount()

    fun getTransactionsByCategory(categoryId: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsByCategory(categoryId)

    suspend fun deleteAllTransactions(): Int = transactionDao.deleteAll()

    // Categories
    fun getAllCategories(): Flow<List<Category>> = categoryDao.getAllCategories()

    suspend fun insertCategory(category: Category): Long =
        categoryDao.insert(category)

    suspend fun updateCategory(category: Category): Int =
        categoryDao.update(category)

    suspend fun deleteCategory(category: Category): Int =
        categoryDao.delete(category)

    suspend fun getCategoryById(id: Long): Category? =
        categoryDao.getCategoryById(id)

    suspend fun getCategoryCount(): Int = categoryDao.getCategoryCount()

    fun getCategoryCountFlow(): Flow<Int> = categoryDao.getCategoryCountFlow()
}