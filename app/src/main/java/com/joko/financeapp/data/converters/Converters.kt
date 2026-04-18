package com.joko.financeapp.data.converters

import androidx.room.TypeConverter
import com.joko.financeapp.data.entities.TransactionType

class Converters {

    @TypeConverter
    fun fromTransactionType(type: TransactionType): String {
        return type.name
    }

    @TypeConverter
    fun toTransactionType(type: String): TransactionType {
        return TransactionType.valueOf(type)
    }
}