package com.example.roomdatabase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavGraph
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.roomdatabase.repository.UserRepository
import com.example.roomdatabase.screen.HomeScreen
import com.example.roomdatabase.screen.LoginScreen
import com.example.roomdatabase.screen.RegisterScreen
import com.example.roomdatabase.ui.theme.RoomDatabaseTheme
import com.example.roomdatabase.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val dao = MyApp.database.userDao()
        val repository = UserRepository(dao)
        val viewModel = UserViewModel(repository)
        setContent {
            RoomDatabaseTheme {
                NavGraph(viewModel)
            }
        }
    }
}

@Composable
fun NavGraph(viewModel: UserViewModel){

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "register"){
        composable("register"){
            RegisterScreen(navController,viewModel)
        }
        composable("login"){
            LoginScreen(navController,viewModel)
        }
        composable("home"){
            HomeScreen(navController)
        }
    }
}
