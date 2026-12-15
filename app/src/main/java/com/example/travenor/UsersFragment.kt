package com.example.travenor

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class UsersFragment : Fragment(R.layout.fragment_users) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvProfileName = view.findViewById<TextView>(R.id.tvProfileName)
        val tvProfileEmail = view.findViewById<TextView>(R.id.tvProfileEmail)
        val btnLogout = view.findViewById<Button>(R.id.btnLogout)

        // Підтягуємо ім'я та email із SharedPreferences, якщо користувач реєструвався
        val sharedPref = requireActivity().getSharedPreferences("TravenorPrefs", Context.MODE_PRIVATE)
        val savedName = sharedPref.getString("USER_NAME", null)
        val savedEmail = sharedPref.getString("USER_EMAIL", null)

        if (!savedName.isNullOrEmpty()) tvProfileName.text = savedName
        if (!savedEmail.isNullOrEmpty()) tvProfileEmail.text = savedEmail

        // Перехід на екран входу (SignInActivity)
        btnLogout.setOnClickListener {
            val intent = Intent(requireContext(), SignInActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }
    }
}