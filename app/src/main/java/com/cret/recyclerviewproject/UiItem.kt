package com.cret.recyclerviewproject

import android.os.Parcelable
import androidx.annotation.DrawableRes
import kotlinx.parcelize.Parcelize

sealed interface UiItem : Parcelable {
    val id: Int
    val text: String
    val isLike: Boolean
}

@Parcelize
data class TextItem(
    override val id: Int,
    override val text: String,
    override val isLike: Boolean
) : UiItem

@Parcelize
data class TextImageItem(
    override val id: Int,
    override val text: String,
    @DrawableRes val imageResId: Int,
    override val isLike: Boolean
) : UiItem