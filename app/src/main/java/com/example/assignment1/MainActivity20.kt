package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity20 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main19)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val ivNext = findViewById<ImageView>(R.id.ivNext)
        ivNext.setOnClickListener {
            val intent = Intent(this, MainActivity21::class.java)
            startActivity(intent)
            finish()
        }

        val ivBack = findViewById<ImageView>(R.id.ivBack) // or use correct id, e.g. ivBack
        ivBack.setOnClickListener {
            finish() // closes Activity2, returns to Activity3
        }

    }
}