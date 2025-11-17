package com.example.expenseco_pilot.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.expenseco_pilot.domain.model.Expense

@Database(
    entities = [Expense::class],
    version = 1,
    exportSchema = false // Good for a starter project
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
}