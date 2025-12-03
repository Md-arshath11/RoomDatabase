package com.example.roomdatabase.room

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val email: String,
    val password: String

)
