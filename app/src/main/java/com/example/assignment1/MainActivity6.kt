package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity6 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main6)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvSearch = findViewById<TextView>(R.id.tvSearch)
        tvSearch.setOnClickListener {
            val intent = Intent(this, MainActivity7::class.java)
            startActivity(intent)
        }


        val ivAdd = findViewById<ImageView>(R.id.ivAdd)
        ivAdd.setOnClickListener {
            val intent = Intent(this, MainActivity16::class.java)
            startActivity(intent)

        }

        val ivNotification = findViewById<ImageView>(R.id.ivNotification)
        ivNotification.setOnClickListener {
            val intent = Intent(this, MainActivity11::class.java)
            startActivity(intent)
            finish()
        }

        val ivProfile = findViewById<ImageView>(R.id.ivProfile)
        ivProfile.setOnClickListener {
            val intent = Intent(this, MainActivity14::class.java)
            startActivity(intent)
            finish()
        }
        val tvHome = findViewById< ImageView>(R.id.ivHome)
        tvHome.setOnClickListener {
            val intent = Intent(this, MainActivity5::class.java)
            startActivity(intent)
            finish()
        }

    }
}