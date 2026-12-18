package com.example.travenor

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)
        supportActionBar?.hide()

        val etName = findViewById<EditText>(R.id.etSignUpName)
        val etEmail = findViewById<EditText>(R.id.etSignUpEmail)
        val etPassword = findViewById<EditText>(R.id.etSignUpPassword)
        val btnSignUp = findViewById<AppCompatButton>(R.id.btnSignUp)
        val tvGoToSignIn = findViewById<TextView>(R.id.tvGoToSignIn)
        val btnBack = findViewById<TextView>(R.id.btnBackSignUp)

        btnSignUp.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Будь ласка, заповніть усі поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password.length < 8) {
                Toast.makeText(this, "Пароль має містити щонайменше 8 символів", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Зберігаємо облікові дані у SharedPreferences
            val sharedPref = getSharedPreferences("TravenorPrefs", Context.MODE_PRIVATE)
            with(sharedPref.edit()) {
                putString("USER_NAME", name)
                putString("USER_EMAIL", email)
                putString("USER_PASSWORD", password)
                apply()
            }

            Toast.makeText(this, "Реєстрація успішна! Увійдіть у акаунт", Toast.LENGTH_SHORT).show()

            // Повертаємося на SignInActivity і передаємо Email
            val intent = Intent(this, SignInActivity::class.java)
            intent.putExtra("REGISTERED_EMAIL", email)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        tvGoToSignIn.setOnClickListener {
            finish()
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}