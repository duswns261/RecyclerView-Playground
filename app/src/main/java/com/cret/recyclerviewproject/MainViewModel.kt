package com.cret.recyclerviewproject

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel() : ViewModel() {

    data class UiState(
        val listA: List<UiItem> = emptyList()
    )

    private val _state: MutableLiveData<UiState> = MutableLiveData(UiState())
    val state: LiveData<UiState> = _state

    init {
        makeList()
    }

    fun makeList() {
        val newList: MutableList<UiItem> = mutableListOf()
        for (i in 0 until 30) {
            newList.add(makeItem(i))
        }
        _state.value = _state.value?.copy(listA = newList)
    }

    fun likeToggle(position: Int) {
        _state.value = _state.value?.copy(
            listA = _state.value?.listA?.map { item ->
                when (item) {
                    is TextItem -> if (item.id == position) item.copy(isLike = !item.isLike) else item
                    is TextImageItem -> if (item.id == position) item.copy(isLike = !item.isLike) else item
                }
            } ?: emptyList()
        )
    }

    private fun makeItem(id: Int, isLike: Boolean = false): UiItem {
        return if (id % 2 == 0) {
            TextItem(
                id = id,
                text = "Content ${id + 1}",
                isLike = isLike)
        } else {
            TextImageItem(
                id = id,
                text = "Content ${id + 1}",
                imageResId = R.drawable.baseline_account_circle_24,
                isLike = isLike
            )
        }
    }
}