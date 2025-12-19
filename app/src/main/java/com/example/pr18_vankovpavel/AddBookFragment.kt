package com.example.pr18_vankovpavel

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class AddBookFragment : Fragment(R.layout.fragment_add_book) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etTitle = view.findViewById<EditText>(R.id.etTitle)
        val etAuthor = view.findViewById<EditText>(R.id.etAuthor)
        val etYear = view.findViewById<EditText>(R.id.etYear)
        val btnSave = view.findViewById<Button>(R.id.btnSave)
        val btnViewAll = view.findViewById<Button>(R.id.btnViewAll)


        val prefs = requireActivity().getSharedPreferences("LibraryPrefs", Context.MODE_PRIVATE)
        val userName = prefs.getString("user_name", "Гость")


        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val author = etAuthor.text.toString().trim()
            val year = etYear.text.toString().trim()

            if (title.isEmpty() || author.isEmpty() || year.isEmpty()) {
                Toast.makeText(requireContext(), "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            saveBook(Book(title, author, year))
            Toast.makeText(requireContext(), "Книга добавлена", Toast.LENGTH_SHORT).show()

            etTitle.text.clear()
            etAuthor.text.clear()
            etYear.text.clear()
        }

        btnViewAll.setOnClickListener {
            (activity as? MainActivity)?.replaceFragment(ListFragment())
        }
    }

    private fun saveBook(book: Book) {
        val prefs = requireActivity().getSharedPreferences("LibraryPrefs", Context.MODE_PRIVATE)
        val gson = Gson()

        // Читаем текущий список
        val json = prefs.getString("books", null)
        val type = object : TypeToken<MutableList<Book>>() {}.type
        val bookList: MutableList<Book> =
            if (json.isNullOrBlank()) mutableListOf() else gson.fromJson(json, type)

        // Добавляем и сохраняем
        bookList.add(book)
        prefs.edit().putString("books", gson.toJson(bookList)).apply()
    }
}
