package com.example.travenor

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Window
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class ForgotPasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)
        supportActionBar?.hide()

        val btnBack = findViewById<TextView>(R.id.btnBackForgot)
        val etEmail = findViewById<EditText>(R.id.etForgotEmail)
        val btnReset = findViewById<AppCompatButton>(R.id.btnResetPassword)

        btnBack.setOnClickListener {
            finish()
        }

        btnReset.setOnClickListener {
            val email = etEmail.text.toString().trim()

            if (email.isEmpty()) {
                Toast.makeText(this, "Введіть ваш Email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Перевіряємо, чи є збережений Email у SharedPreferences (або дозволяємо демонстрацію)
            val sharedPref = getSharedPreferences("TravenorPrefs", Context.MODE_PRIVATE)
            val savedEmail = sharedPref.getString("USER_EMAIL", null)

            if (savedEmail != null && email != savedEmail) {
                Toast.makeText(this, "Користувача з таким Email не знайдено", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            showCheckEmailPopup()
        }
    }

    private fun showCheckEmailPopup() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_check_email)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(
            android.view.ViewGroup.LayoutParams.MATCH_PARENT,
            android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        )

        // При закритті Pop Up (натисканням на затемнений фон) повертаємось на SignInActivity
        dialog.setOnDismissListener {
            finish()
        }

        dialog.show()
    }
}