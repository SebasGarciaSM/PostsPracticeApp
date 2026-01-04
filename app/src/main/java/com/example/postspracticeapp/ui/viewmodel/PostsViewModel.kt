package com.example.postspracticeapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postspracticeapp.domain.interfaces.IPostsRepository
import com.example.postspracticeapp.ui.PostsState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostsViewModel @Inject constructor(
    private val repository: IPostsRepository
) : ViewModel() {

    private val _postsState = MutableStateFlow<PostsState>(PostsState.Loading)
    val postsState: StateFlow<PostsState> = _postsState

    init {
        viewModelScope.launch {
            _postsState.emit(PostsState.Loading)
            try {
                val data = repository.getPosts()
                _postsState.emit(PostsState.Success(data))
            } catch (e: Exception) {
                _postsState.emit(PostsState.Error(e.toString()))
            }
        }
    }

}