package com.app.composeapp.ui.theme.GETPost

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.composeapp.domain.model.Post
import com.app.composeapp.domain.usecase.GetPostsUseCase
import com.app.composeapp.ui.theme.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewModel @Inject constructor(
    private val getPostsUseCase: GetPostsUseCase ) :ViewModel(){

        private val _uiState =
            MutableStateFlow<UiState<List<Post>>>(UiState.Loading)

    val uiState = _uiState.asStateFlow()

    fun loadPosts(){
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val posts = getPostsUseCase.execute()
                _uiState.value = UiState.Success(posts)
            }
            catch (e:Exception){
                _uiState.value = UiState.Error(e.message ?:"Something went wrong" )
            }
        }
    }




}