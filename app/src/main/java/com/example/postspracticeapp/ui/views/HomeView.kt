package com.example.postspracticeapp.ui.views

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.postspracticeapp.ui.PostsState
import com.example.postspracticeapp.ui.viewmodel.PostsViewModel

@Composable
fun HomeView(viewModel: PostsViewModel = hiltViewModel()) {

    val postsState = viewModel.postsState.collectAsState()

    HomeViewContent(
        modifier = Modifier.fillMaxSize(),
        postsState = postsState.value,
    )
}

@Composable
private fun HomeViewContent(
    modifier: Modifier = Modifier,
    postsState: PostsState,
) {
    Scaffold(modifier = modifier) { innerPadding ->
        when (postsState) {
            is PostsState.Error -> {
                Text(postsState.message)
            }

            PostsState.Loading -> {
                CircularProgressIndicator()
            }

            is PostsState.Success -> {
                val posts = postsState.data
                LazyColumn(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                ) {
                    items(posts) { post ->
                        ListItem(
                            headlineContent = { Text(post.title ?: "") },
                            overlineContent = { Text(post.id.toString()) },
                        )
                    }
                }
            }
        }
    }
}