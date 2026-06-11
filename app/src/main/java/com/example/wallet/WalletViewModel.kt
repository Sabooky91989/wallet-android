package com.example.wallet

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class WalletViewModel : ViewModel() {
    private val _transactions = MutableStateFlow(listOf<String>())
    val transactions = _transactions.asStateFlow()

    private val _balance = MutableStateFlow(0)
    val balance = _balance.asStateFlow()

    fun addTransaction(amount: Int, category: String) {
        if (amount <= 0) return
        _transactions.value = _transactions.value + "Added: $$amount to $category"
        _balance.value += amount
    }

    fun withdrawTransaction(amount: Int) {
        if (amount <= 0) return
        if (_balance.value >= amount) {
            _transactions.value = _transactions.value + "Withdrew: $$amount"
            _balance.value -= amount
        } else {
            _transactions.value = _transactions.value + "Withdrawal failed: Insufficient funds"
        }
    }

    fun transferMoneyTo(friend: String, amount: Int): Boolean {
        if (amount <= 0 || friend.isBlank()) return false
        return if (_balance.value >= amount) {
            _balance.value -= amount
            _transactions.value = _transactions.value + "Transferred: $$amount to $friend"
            true
        } else {
            _transactions.value = _transactions.value + "Transfer failed: Insufficient funds to $friend"
            false
        }
    }

    // 🔧 เพิ่มฟังก์ชันนี้เพื่อรองรับโค้ดเก่า
    fun transferMoney(friend: String, amount: Int) {
        transferMoneyTo(friend, amount)
    }
}
