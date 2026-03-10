package com.example.rustoreapplication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FirstActivity : AppCompatActivity() {

    private lateinit var editTextInput: EditText
    private lateinit var btnOpenSecond: Button
    private lateinit var btnCall: Button
    private lateinit var btnShare: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_first)

        initViews()
        setupListeners()
    }

    private fun initViews() {
        editTextInput = findViewById(R.id.editTextInput)
        btnOpenSecond = findViewById(R.id.btnOpenSecond)
        btnCall = findViewById(R.id.btnCall)
        btnShare = findViewById(R.id.btnShare)
    }

    private fun setupListeners() {
        // открытие второй Activity
        btnOpenSecond.setOnClickListener {
            val inputText = editTextInput.text.toString()

            if (inputText.isBlank()) {
                showToast("Введите текст перед открытием")
                return@setOnClickListener
            }

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("EXTRA_TEXT", inputText)
            startActivity(intent)
        }

        // звонок
        btnCall.setOnClickListener {
            val phoneNumber = editTextInput.text.toString()

            if (phoneNumber.isBlank()) {
                showToast("Введите номер телефона")
                return@setOnClickListener
            }

            if (!isValidPhoneNumber(phoneNumber)) {
                showToast("Введите корректный номер телефона")
                return@setOnClickListener
            }

            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phoneNumber")
            }

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                showToast("Нет приложения для звонков")
            }
        }

        // поделиться текстом
        btnShare.setOnClickListener {
            val textToShare = editTextInput.text.toString()

            if (textToShare.isBlank()) {
                showToast("Введите текст для отправки")
                return@setOnClickListener
            }
            val sendIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, textToShare)
                type = "text/plain"
            }
            val shareIntent = Intent.createChooser(sendIntent, "Поделиться через...")
            startActivity(shareIntent)
        }
    }

    private fun isValidPhoneNumber(phone: String): Boolean {
        // Простая валидация - только цифры, +, -, пробелы
        val phoneRegex = "^[+]?[0-9\\-\\s]+$".toRegex()
        return phone.matches(phoneRegex) && phone.replace(Regex("[^0-9]"), "").length >= 7
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}