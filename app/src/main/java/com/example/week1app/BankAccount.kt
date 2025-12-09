package com.example.week1app

class BankAccount(
    private var balance: Double = 0.0
) {
    fun deposit(amount: Double) {
        if (amount > 0) balance += amount
    }

    fun withdraw(amount: Double): Boolean {
        return if (amount <= balance) {
            balance -= amount
            true

        } else false
    }

    fun getBalance(): String = "$%.2f".format(balance)

}
