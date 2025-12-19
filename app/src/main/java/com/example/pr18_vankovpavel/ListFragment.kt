package com.example.pr18_vankovpavel

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ListFragment : Fragment(R.layout.fragment_list) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvDisplay = view.findViewById<TextView>(R.id.tvDisplay)
        val btnBack = view.findViewById<Button>(R.id.btnBack)

        val prefs = requireActivity().getSharedPreferences("LibraryPrefs", Context.MODE_PRIVATE)
        val json = prefs.getString("books", null)

        if (!json.isNullOrBlank()) {
            val type = object : TypeToken<List<Book>>() {}.type
            val books: List<Book> = Gson().fromJson(json, type)

            val result = StringBuilder()
            books.forEach {
                result.append("${it.title}\nАвтор: ${it.author}\nГод: ${it.year}\n\n")
            }
            tvDisplay.text = result.toString()
        } else {
            tvDisplay.text = "Список пуст"
        }

        btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }
}
