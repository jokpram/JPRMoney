package com.joko.financeapp.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.ui.graphics.vector.ImageVector

object CategoryIconMapping {
    val iconMap: Map<String, ImageVector> = mapOf(
        "ic_food" to Icons.Rounded.Fastfood,
        "ic_transport" to Icons.Rounded.DirectionsCar,
        "ic_shopping" to Icons.Rounded.ShoppingCart,
        "ic_entertainment" to Icons.Rounded.Movie,
        "ic_health" to Icons.Rounded.MedicalServices,
        "ic_education" to Icons.Rounded.School,
        "ic_bills" to Icons.Rounded.Receipt,
        "ic_salary" to Icons.Rounded.AttachMoney,
        "ic_bonus" to Icons.Rounded.CardGiftcard,
        "ic_investment" to Icons.Rounded.TrendingUp,
        "ic_other" to Icons.Rounded.Category,
        "ic_home" to Icons.Rounded.Home,
        "ic_flight" to Icons.Rounded.Flight,
        "ic_fitness" to Icons.Rounded.FitnessCenter,
        "ic_pet" to Icons.Rounded.Pets,
        "ic_phone" to Icons.Rounded.PhoneAndroid,
        "ic_laptop" to Icons.Rounded.Computer,
        "ic_coffee" to Icons.Rounded.LocalCafe,
        "ic_drink" to Icons.Rounded.LocalBar,
        "ic_child" to Icons.Rounded.ChildCare,
        "ic_spa" to Icons.Rounded.Spa,
        "ic_wallet" to Icons.Rounded.AccountBalanceWallet,
        "ic_savings" to Icons.Rounded.Savings
    )

    fun getIconByName(name: String): ImageVector {
        return iconMap[name] ?: Icons.Rounded.Category
    }

    fun getAllIcons(): List<Pair<String, ImageVector>> {
        return iconMap.toList()
    }
}
