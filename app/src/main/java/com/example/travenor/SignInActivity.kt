package com.example.travenor

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class SignInActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)
        supportActionBar?.hide()
        val tvForgetPassword = findViewById<TextView>(R.id.tvForgetPassword)

        tvForgetPassword.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }
        val etEmail = findViewById<EditText>(R.id.etSignInEmail)
        val etPassword = findViewById<EditText>(R.id.etSignInPassword)
        val btnSignIn = findViewById<AppCompatButton>(R.id.btnSignIn)
        val tvGoToSignUp = findViewById<TextView>(R.id.tvGoToSignUp)
        val btnBack = findViewById<TextView>(R.id.btnBackSignIn)

        // Якщо дані передані після реєстрації через Intent, підставляємо Email
        intent.getStringExtra("REGISTERED_EMAIL")?.let {
            etEmail.setText(it)
        }

        btnSignIn.setOnClickListener {
            val inputEmail = etEmail.text.toString().trim()
            val inputPassword = etPassword.text.toString()

            if (inputEmail.isEmpty() || inputPassword.isEmpty()) {
                Toast.makeText(this, "Заповніть Email та пароль", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Зчитуємо збережені дані користувача з SharedPreferences
            val sharedPref = getSharedPreferences("TravenorPrefs", Context.MODE_PRIVATE)
            val savedEmail = sharedPref.getString("USER_EMAIL", null)
            val savedPassword = sharedPref.getString("USER_PASSWORD", null)
            val savedName = sharedPref.getString("USER_NAME", "Користувач")

            if (savedEmail == null) {
                Toast.makeText(this, "Акаунт не знайдено. Спочатку зареєструйтесь (Sign up)", Toast.LENGTH_LONG).show()
            } else if (inputEmail == savedEmail && inputPassword == savedPassword) {
                Toast.makeText(this, "Вітаємо, $savedName!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("USER_NAME", savedName)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Невірний Email або пароль", Toast.LENGTH_SHORT).show()
            }
        }

        tvGoToSignUp.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}