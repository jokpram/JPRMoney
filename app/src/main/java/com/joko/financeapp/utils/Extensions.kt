package com.joko.financeapp.utils

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Double.formatCurrency(): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    return formatter.format(this).replace("Rp", "Rp ")
}

fun Date.toFormattedDate(): String {
    val formatter = SimpleDateFormat("dd MMM yyyy", Locale("id"))
    return formatter.format(this)
}

fun Long.toFormattedDate(): String {
    return Date(this).toFormattedDate()
}