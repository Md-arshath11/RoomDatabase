package com.example.roomdatabase.repository

import com.example.roomdatabase.room.UserDao
import com.example.roomdatabase.room.UserEntity

class UserRepository(private val userDao: UserDao) {

    suspend fun register(user: UserEntity) {
        userDao.registerUser(user)
    }

    suspend fun login(email: String, password: String): UserEntity? {
        return userDao.loginUser(email, password)
    }
    suspend fun getAllUsers(): List<UserEntity> {
        return userDao.getAllUsers()
    }

}