package com.financetracker.app

import com.financetracker.app.data.model.Transaction
import com.financetracker.app.data.model.TransactionType
import com.financetracker.app.data.model.calculateBalanceSummary
import org.junit.Assert.assertEquals
import org.junit.Test

class TransactionTest {

    @Test
    fun calculateBalanceSummary_sumsIncomeAndExpenses() {
        val transactions = listOf(
            Transaction("1", "Salary", "Income", 3500.0, TransactionType.INCOME, "Dec 1"),
            Transaction("2", "Groceries", "Food", 125.50, TransactionType.EXPENSE, "Dec 2"),
            Transaction("3", "Utilities", "Bills", 74.50, TransactionType.EXPENSE, "Dec 3")
        )

        val summary = calculateBalanceSummary(transactions)

        assertEquals(3500.0, summary.totalIncome, 0.001)
        assertEquals(200.0, summary.totalExpenses, 0.001)
        assertEquals(3300.0, summary.netBalance, 0.001)
    }

    @Test
    fun calculateBalanceSummary_emptyListReturnsZeroes() {
        val summary = calculateBalanceSummary(emptyList())

        assertEquals(0.0, summary.totalIncome, 0.001)
        assertEquals(0.0, summary.totalExpenses, 0.001)
        assertEquals(0.0, summary.netBalance, 0.001)
    }
}
