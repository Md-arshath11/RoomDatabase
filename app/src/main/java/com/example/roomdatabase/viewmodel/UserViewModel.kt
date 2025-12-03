package com.example.roomdatabase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomdatabase.repository.UserRepository
import com.example.roomdatabase.room.UserEntity
import kotlinx.coroutines.launch

class UserViewModel(private val repository: UserRepository): ViewModel() {
    var loginSuccess by mutableStateOf(false)
    var users by mutableStateOf<List<UserEntity>>(emptyList())

    fun registerUser(email: String, password: String) {
        viewModelScope.launch {
            repository.register(UserEntity(email, password))
        }
    }

        fun loginUser(email: String, password: String) {
            viewModelScope.launch {
                loginSuccess = repository.login(email, password) != null
            }
        }

        fun getAllUsers() {
            viewModelScope.launch {
                users = repository.getAllUsers()
            }
        }
    }






