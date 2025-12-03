package com.example.roomdatabase

import android.app.Application
import androidx.room.Room
import com.example.roomdatabase.room.UserDatabase

class MyApp: Application() {
    companion object{
        lateinit var database: UserDatabase
    }
    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            applicationContext,
            UserDatabase::class.java,
            "user_database"
        ).build()
}
}