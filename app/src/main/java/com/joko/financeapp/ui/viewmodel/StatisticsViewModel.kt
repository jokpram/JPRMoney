package com.joko.financeapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.joko.financeapp.data.entities.Category
import com.joko.financeapp.data.entities.TransactionType
import com.joko.financeapp.data.repository.FinanceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class StatisticsViewModel(
    private val repository: FinanceRepository
) : ViewModel() {

    val totalExpense: StateFlow<Double> = repository.getTotalExpense()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalIncome: StateFlow<Double> = repository.getTotalIncome()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val expenseByCategory: StateFlow<List<Triple<Category, Double, Float>>> = combine(
        repository.getAllTransactions(),
        repository.getAllCategories()
    ) { transactions, categories ->
        val expenseTransactions = transactions.filter { it.type == TransactionType.EXPENSE }
        val totalExpense = expenseTransactions.sumOf { it.amount }

        categories.mapNotNull { category ->
            val categoryExpense = expenseTransactions
                .filter { it.categoryId == category.id }
                .sumOf { it.amount }

            if (categoryExpense > 0) {
                val percentage = if (totalExpense > 0) (categoryExpense / totalExpense * 100).toFloat() else 0f
                Triple(category, categoryExpense, percentage)
            } else {
                null
            }
        }.sortedByDescending { it.second }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val incomeByCategory: StateFlow<List<Triple<Category, Double, Float>>> = combine(
        repository.getAllTransactions(),
        repository.getAllCategories()
    ) { transactions, categories ->
        val incomeTransactions = transactions.filter { it.type == TransactionType.INCOME }
        val totalIncome = incomeTransactions.sumOf { it.amount }

        categories.mapNotNull { category ->
            val categoryIncome = incomeTransactions
                .filter { it.categoryId == category.id }
                .sumOf { it.amount }

            if (categoryIncome > 0) {
                val percentage = if (totalIncome > 0) (categoryIncome / totalIncome * 100).toFloat() else 0f
                Triple(category, categoryIncome, percentage)
            } else {
                null
            }
        }.sortedByDescending { it.second }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    class Factory(private val repository: FinanceRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(StatisticsViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return StatisticsViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}