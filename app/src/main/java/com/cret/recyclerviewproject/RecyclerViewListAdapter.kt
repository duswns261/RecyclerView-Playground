package com.cret.recyclerviewproject

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cret.recyclerviewproject.RecyclerViewListAdapter.MyViewHolder.TextImageItemViewHolder
import com.cret.recyclerviewproject.RecyclerViewListAdapter.MyViewHolder.TextItemViewHolder
import com.cret.recyclerviewproject.databinding.ItemImageTextBinding
import com.cret.recyclerviewproject.databinding.ItemTextBinding

class RecyclerViewListAdapter(
    private val itemClick: (position: Int) -> Unit
) : ListAdapter<UiItem, RecyclerView.ViewHolder>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<UiItem>() {
            override fun areItemsTheSame(
                oldItem: UiItem,
                newItem: UiItem
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: UiItem,
                newItem: UiItem
            ): Boolean {
                return oldItem == newItem
            }
        }
    }

    sealed class MyViewHolder(root: View) : RecyclerView.ViewHolder(root) {
        abstract val contentTextView: TextView

        open fun bindCommon(item: UiItem) {
            contentTextView.text = item.text
            contentTextView.isSelected = item.isLike //text_like_selector.xml을 이용하여 컬러 자동변경
        }
        abstract fun bind(item: UiItem)

        class TextItemViewHolder(private val binding: ItemTextBinding) : MyViewHolder(binding.root) {
            override val contentTextView: TextView
                get() = binding.tvContent
            override fun bind(
                item: UiItem,
            ) {
                bindCommon(item)
            }
        }

        class TextImageItemViewHolder(private val binding: ItemImageTextBinding) : MyViewHolder(binding.root) {
            override val contentTextView: TextView
                get() = binding.tvContent
            override fun bind(
                item: UiItem,
            ) {
                bindCommon(item)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {

        val inflate = LayoutInflater.from(parent.context)
        return when (viewType) {
            R.layout.item_text -> TextItemViewHolder(ItemTextBinding.inflate(inflate, parent, false))
            R.layout.item_image_text -> TextImageItemViewHolder(ItemImageTextBinding.inflate(inflate, parent, false))
            else -> error("unknown viewType = $viewType")
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        (holder as MyViewHolder).bind(getItem(position))
        holder.itemView.setOnClickListener {
            itemClick.invoke(position)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is TextItem -> R.layout.item_text
            is TextImageItem -> R.layout.item_image_text
        }
    }
}