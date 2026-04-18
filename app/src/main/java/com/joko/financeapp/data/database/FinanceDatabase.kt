package com.joko.financeapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.joko.financeapp.data.converters.Converters
import com.joko.financeapp.data.dao.CategoryDao
import com.joko.financeapp.data.dao.TransactionDao
import com.joko.financeapp.data.entities.Category
import com.joko.financeapp.data.entities.Transaction
import com.joko.financeapp.data.entities.TransactionType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Transaction::class, Category::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FinanceDatabase : RoomDatabase() {

    abstract fun transactionDao(): TransactionDao
    abstract fun categoryDao(): CategoryDao

    companion object {
        @Volatile
        private var INSTANCE: FinanceDatabase? = null

        fun getDatabase(context: Context): FinanceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FinanceDatabase::class.java,
                    "finance_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateCategories(database.categoryDao())
                    }
                }
            }

            suspend fun populateCategories(categoryDao: CategoryDao) {
                val defaultCategories = listOf(
                    Category(name = "Makanan", icon = "ic_food", isDefault = true),
                    Category(name = "Transportasi", icon = "ic_transport", isDefault = true),
                    Category(name = "Belanja", icon = "ic_shopping", isDefault = true),
                    Category(name = "Hiburan", icon = "ic_entertainment", isDefault = true),
                    Category(name = "Kesehatan", icon = "ic_health", isDefault = true),
                    Category(name = "Pendidikan", icon = "ic_education", isDefault = true),
                    Category(name = "Tagihan", icon = "ic_bills", isDefault = true),
                    Category(name = "Gaji", icon = "ic_salary", isDefault = true),
                    Category(name = "Bonus", icon = "ic_bonus", isDefault = true),
                    Category(name = "Investasi", icon = "ic_investment", isDefault = true),
                    Category(name = "Lainnya", icon = "ic_other", isDefault = true)
                )
                defaultCategories.forEach { categoryDao.insert(it) }
            }
        }
    }
}