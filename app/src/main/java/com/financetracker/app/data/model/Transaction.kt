package com.financetracker.app.data.model

/**
 * Classifies whether a financial entry adds to or deducts from the balance.
 */
enum class TransactionType {
    INCOME,
    EXPENSE
}

/**
 * Represents a single financial transaction recorded by the user.
 */
data class Transaction(
    val id: String,
    val title: String,
    val category: String,
    val amount: Double,
    val type: TransactionType,
    val dateLabel: String
)

/**
 * Computes total income, total expenses, and net balance from a list of transactions.
 */
fun calculateBalanceSummary(transactions: List<Transaction>): BalanceSummary {
    val income = transactions
        .filter { it.type == TransactionType.INCOME }
        .sumOf { it.amount }
    val expenses = transactions
        .filter { it.type == TransactionType.EXPENSE }
        .sumOf { it.amount }
    return BalanceSummary(
        totalIncome = income,
        totalExpenses = expenses,
        netBalance = income - expenses
    )
}

/**
 * Aggregated balance metrics for display on the dashboard.
 */
data class BalanceSummary(
    val totalIncome: Double,
    val totalExpenses: Double,
    val netBalance: Double
)
