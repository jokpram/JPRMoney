package com.joko.financeapp.di

import android.content.Context
import com.joko.financeapp.data.database.FinanceDatabase
import com.joko.financeapp.data.repository.FinanceRepository

class AppContainer(context: Context) {

    private val database: FinanceDatabase by lazy {
        FinanceDatabase.getDatabase(context)
    }

    val repository: FinanceRepository by lazy {
        FinanceRepository(
            transactionDao = database.transactionDao(),
            categoryDao = database.categoryDao()
        )
    }
}

