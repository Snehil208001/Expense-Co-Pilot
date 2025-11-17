package com.example.expenseco_pilot.data.repository

import com.example.expenseco_pilot.data.local.ExpenseDao
import com.example.expenseco_pilot.domain.model.Expense
import com.example.expenseco_pilot.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(
    private val dao: ExpenseDao
) : ExpenseRepository {

    override fun getAllExpenses(): Flow<List<Expense>> {
        return dao.getAllExpenses()
    }

    override suspend fun addExpense(expense: Expense) {
        dao.insertExpense(expense)
    }
}