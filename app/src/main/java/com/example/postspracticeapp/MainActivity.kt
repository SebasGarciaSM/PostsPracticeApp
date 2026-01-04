package com.example.postspracticeapp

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
import com.example.postspracticeapp.data.repositories_impl.PostsRepositoryImpl
import com.example.postspracticeapp.data.services.PostsApiService
import com.example.postspracticeapp.ui.theme.PostsPracticeAppTheme
import com.example.postspracticeapp.ui.viewmodel.PostsViewModel
import com.example.postspracticeapp.ui.views.HomeView
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(PostsApiService::class.java)

        setContent {
            PostsPracticeAppTheme {
                HomeView(viewModel = PostsViewModel(repository = PostsRepositoryImpl(api = apiService)))
            }
        }
    }
}