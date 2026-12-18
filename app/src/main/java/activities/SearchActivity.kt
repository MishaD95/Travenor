package com.example.travenor.activities

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.travenor.R
import com.example.travenor.adapters.MyListAdapter

class SearchActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var fullList: ArrayList<String>
    private lateinit var displayList: ArrayList<String>
    private lateinit var adapter: MyListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)
        supportActionBar?.hide()

        listView = findViewById(R.id.list_view)
        val btnBackSearch = findViewById<TextView>(R.id.btnBackSearch)
        val tvCancelSearch = findViewById<TextView>(R.id.tvCancelSearch)
        val etSearchQuery = findViewById<EditText>(R.id.etSearchQuery)

        val baseTitles = listOf(
            "Niladri Reservoir",
            "Casa Las Tirtugas",
            "Aonang Villa Resort",
            "Rangauti Resort"
        )

        // Генерація елементів списку в циклі (вимога п. 4 методички)
        fullList = ArrayList()
        for (i in 0 until 10) {
            val name = baseTitles[i % baseTitles.size]
            fullList.add(if (i < 4) name else "$name #${i + 1}")
        }
        displayList = ArrayList(fullList)

        adapter = MyListAdapter(this, displayList) { title, location, imageRes ->
            val intent = Intent(this, DetailsActivity::class.java).apply {
                putExtra("OPEN_DETAILS_TITLE", title)
                putExtra("OPEN_DETAILS_LOCATION", location)
                putExtra("OPEN_DETAILS_IMAGE", imageRes)
            }
            startActivity(intent)
        }
        listView.adapter = adapter

        // Живий пошук у рядку "Search Places"
        etSearchQuery.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim().lowercase()
                displayList.clear()
                if (query.isEmpty()) {
                    displayList.addAll(fullList)
                } else {
                    displayList.addAll(fullList.filter { it.lowercase().contains(query) })
                }
                adapter.notifyDataSetChanged()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Видалення елемента списку після тривалого натискання (вимога п. 5 методички)
        listView.setOnItemLongClickListener { _, _, position, _ ->
            val removedItem = displayList[position]
            AlertDialog.Builder(this)
                .setTitle("Видалення локації")
                .setMessage("Видалити \"$removedItem\" зі списку?")
                .setPositiveButton("Видалити") { _, _ ->
                    displayList.removeAt(position)
                    fullList.remove(removedItem)
                    adapter.notifyDataSetChanged()
                    Toast.makeText(this, "Видалено: $removedItem", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Скасувати", null)
                .show()
            true
        }

        btnBackSearch.setOnClickListener { finish() }
        tvCancelSearch.setOnClickListener {
            etSearchQuery.text.clear()
            finish()
        }
    }
}