package com.example.rustoreapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private lateinit var textViewReceived: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        initViews()
        receiveData()
        setupListeners()
    }

    private fun initViews() {
        textViewReceived = findViewById(R.id.textViewReceived)
        btnBack = findViewById(R.id.btnBack)
    }

    private fun receiveData() {
        val receivedText = intent.getStringExtra("EXTRA_TEXT")

        if (receivedText != null) {
            textViewReceived.text = "Получено: $receivedText"
        } else {
            textViewReceived.text = "Данные не получены"
            showToast("Ошибка получения данных")
        }
    }

    private fun setupListeners() {
        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}