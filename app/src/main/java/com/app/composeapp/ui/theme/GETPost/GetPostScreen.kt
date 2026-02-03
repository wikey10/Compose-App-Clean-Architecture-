package com.app.composeapp.ui.theme.GETPost

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.app.composeapp.domain.model.Post
import com.app.composeapp.ui.theme.common.UiState

@Composable
fun PostScreen(
    viewModel: PostViewModel = hiltViewModel(),

){
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadPosts()
    }

    Column(modifier = Modifier.padding(14.dp)
        ) {
        when(state){
            is UiState.Loading ->{
                Box(modifier = Modifier.fillMaxSize()) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

            }

            is UiState.Success->{
                val posts = (state as UiState.Success<List<Post>>).data

                LazyColumn(
                    contentPadding = PaddingValues(12.dp)
                ) {
                    items(posts) { post ->
                        Text(
                            text = post.title,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
            is UiState.Error -> {
                val message =
                    (state as UiState.Error).msg

                Text(
                    text = message,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    color = Color.Red
                )
            }
        }
    }
}