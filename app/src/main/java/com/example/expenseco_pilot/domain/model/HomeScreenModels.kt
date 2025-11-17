package com.example.expenseco_pilot.domain.model // Or your '...homescreen.ui' package

import androidx.annotation.DrawableRes
import com.example.expenseco_pilot.R

// --- DATA MODEL FOR TRANSACTIONS ---
data class Transaction(
    val id: Int,
    val title: String,
    val date: String,
    val amount: String,
    val type: TransactionType,
    @DrawableRes val icon: Int
)

enum class TransactionType {
    INCOME, EXPENSE
}

// --- DATA MODEL FOR CONTACTS ---
data class Contact(
    val id: Int,
    @DrawableRes val image: Int
)

// --- Dummy data lists have been removed ---