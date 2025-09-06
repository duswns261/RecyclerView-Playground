package com.cret.recyclerviewproject

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.cret.recyclerviewproject.databinding.ActivityMainBinding
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    private var itemId: Int = 0

    private var toast: Toast? = null
    private var throttleJob: Job? = null

    private lateinit var adapter: RecyclerViewListAdapter
    private val items = mutableListOf<TextItemWithLike>()

    private val model: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        makeList(items)
        setupRecyclerView()
    }

    private fun makeList(items: MutableList<TextItemWithLike>) {
        for (i in 0 until 50) {
            items.add(TextItemWithLike(itemId++, "Contents ${i+1}", false))
        }
    }

    private fun setupRecyclerView() {
        adapter = RecyclerViewListAdapter(itemClick = { position ->
            likeToggle(position)
        })
        adapter.submitList(items.toList())
        binding.recyclerView.apply {
            adapter = this@MainActivity.adapter
            layoutManager = LinearLayoutManager(this@MainActivity)
            addItemDecoration(CustomDividerItemDecoration(this@MainActivity))
        }
    }

    private fun likeToggle(position: Int) {
//        val item = items[position]
//        item.isLike = !item.isLike
//        adapter.submitList(items.toList())
        adapter.submitList(items.mapIndexed { index, textItemWithLike ->
            if (index == position) textItemWithLike.copy(isLike = !textItemWithLike.isLike)
            else textItemWithLike
        }.also {
          items.clear()
          items.addAll(it)
        })
    }

    private fun startThrottle(timerMs: Long = 500L) {
        throttleJob?.cancel()
        throttleJob = lifecycleScope.launch {
            while(isActive) {
                delay(timerMs)

            }
        }
    }

    fun showToastMessage(message: String) {
        toast?.cancel()
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}