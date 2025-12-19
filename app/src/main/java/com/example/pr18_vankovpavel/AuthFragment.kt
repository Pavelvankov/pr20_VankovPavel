package com.example.pr18_vankovpavel

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class AuthFragment : Fragment(R.layout.fragment_auth) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etLogin = view.findViewById<EditText>(R.id.etLogin)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val login = etLogin.text.toString().trim()

            if (login.isBlank()) {
                Toast.makeText(requireContext(), "Введите логин!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val prefs = requireActivity().getSharedPreferences("LibraryPrefs", Context.MODE_PRIVATE)
            prefs.edit().putString("user_name", login).apply()

            (activity as? MainActivity)?.replaceFragment(AddBookFragment())
        }
    }
}
