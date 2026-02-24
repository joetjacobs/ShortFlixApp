package com.shortflix.app.data

class AuthRepository {
    private val users = mutableMapOf("demo@shortflix.com" to "password123")

    fun login(email: String, password: String): Boolean {
        return users[email.trim()] == password
    }

    fun register(email: String, password: String): Boolean {
        val normalizedEmail = email.trim()
        if (normalizedEmail in users) return false
        users[normalizedEmail] = password
        return true
    }
}
