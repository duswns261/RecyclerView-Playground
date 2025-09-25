package com.cret.recyclerviewproject

import android.os.Parcelable
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.parcelize.Parcelize

class ViewModelLiveData(private val saved: SavedStateHandle) : ViewModel() {

    @Parcelize
    data class UiState(
        val listA: List<UiItem> = emptyList()
    ) : Parcelable

    // SavedSateHandle과 연동된 LiveData로 상태 보관(프로세스 종료 후 복원까지 고려)
    private val _state: MutableLiveData<UiState> = saved.getLiveData("ui", UiState())
    val state: LiveData<UiState> = _state

    // 상태 갱신 헬퍼
    private fun update(reducer: (UiState) -> UiState) {
        val cur = _state.value ?: UiState()
        val next = reducer(cur)
        _state.value = next
        saved["ui"] = next
    }

    fun makeList() = update { s ->
        val newList: MutableList<UiItem> = mutableListOf()
        for (i in 0 until 60) {
            newList.add(makeItem(i))
        }
        s.copy(listA = newList)
    }

    fun likeToggle(position: Int) = update { s ->
        s.copy(
            listA = s.listA.map { item ->
                when (item) {
                    is TextItem -> if (item.id == position) item.copy(isLike = !item.isLike) else item
                    is TextImageItem -> if (item.id == position) item.copy(isLike = !item.isLike) else item
                }
            }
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