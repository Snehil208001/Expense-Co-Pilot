package com.example.expenseco_pilot.mainui.homescreen.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expenseco_pilot.domain.model.Expense
import com.example.expenseco_pilot.domain.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: ExpenseRepository
) : ViewModel() {

    // This gets all expenses from your Room database as a cold Flow
    // and turns it into a hot StateFlow for the UI to collect.
    val expenses: StateFlow<List<Expense>> = repository.getAllExpenses()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    // A simple function to add a sample expense to prove the UI works
    fun addSampleExpense() {
        viewModelScope.launch {
            val sampleExpense = Expense(
                merchantName = listOf("Coffee Shop", "Grocery Store", "Amazon", "Gas Station").random(),
                amount = Random.nextDouble(5.0, 150.0),
                category = listOf("Food", "Shopping", "Transport").random(),
                date = System.currentTimeMillis()
            )
            repository.addExpense(sampleExpense)
        }
    }
}