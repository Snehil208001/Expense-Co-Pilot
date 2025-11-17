package com.example.expenseco_pilot.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val merchantName: String,
    val amount: Double,
    val category: String,
    val date: Long // We'll store the date as a Long (timestamp)
)