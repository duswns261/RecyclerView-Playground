package com.cret.recyclerviewproject

import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    private val _items = mutableListOf<TextItemWithLike>()

    val items: List<TextItemWithLike>
        get() = _items

    fun changeLike(position: Int) {
        val item = _items[position]
        item.isLike = !item.isLike
    }
}