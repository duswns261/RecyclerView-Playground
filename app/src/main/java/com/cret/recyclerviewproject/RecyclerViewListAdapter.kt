package com.cret.recyclerviewproject

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cret.recyclerviewproject.databinding.ItemTextBinding

class RecyclerViewListAdapter(
    private val itemClick: (position: Int) -> Unit
) : ListAdapter<TextItemWithLike, RecyclerViewListAdapter.MyViewHolder>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<TextItemWithLike>() {
            override fun areItemsTheSame(
                oldItem: TextItemWithLike,
                newItem: TextItemWithLike
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: TextItemWithLike,
                newItem: TextItemWithLike
            ): Boolean {
                return oldItem == newItem
            }
        }
    }

    inner class MyViewHolder(private val binding: ItemTextBinding) : RecyclerView.ViewHolder(binding.root) {
        val root = binding.root
        val text = binding.itemText
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        return MyViewHolder(ItemTextBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        holder.text.text = item.text

        val colorRes = if (item.isLike) R.color.gray else R.color.black
        holder.text.setTextColor(ContextCompat.getColor(holder.root.context, colorRes))

        holder.root.setOnClickListener {
            val position = holder.adapterPosition
            if (position != RecyclerView.NO_POSITION) itemClick?.invoke(position)
        }
    }
}