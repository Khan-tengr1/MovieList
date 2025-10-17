package com.example.movielist.screen

sealed interface MovieListUiEvent {
    data class Paginate(val category: String) : MovieListUiEvent
    object Navigate: MovieListUiEvent
}