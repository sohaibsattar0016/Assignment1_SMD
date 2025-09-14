package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity14 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main13)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val ivSearch = findViewById<ImageView>(R.id.search)
        ivSearch.setOnClickListener {
            startActivity(Intent(this, MainActivity6::class.java))
            finish()
        }

        val ivAdd = findViewById<ImageView>(R.id.add)
        ivAdd.setOnClickListener {
            startActivity(Intent(this, MainActivity16::class.java))

        }

        val ivHighlights = findViewById<ImageView>(R.id.high)
        ivHighlights.setOnClickListener {
            startActivity(Intent(this, MainActivity17::class.java))

        }

        val ivNotification = findViewById<ImageView>(R.id.notify)
        ivNotification.setOnClickListener {
            startActivity(Intent(this, MainActivity11::class.java))
            finish()
        }

        val btnEdit = findViewById<Button>(R.id.btnEdit)
        btnEdit.setOnClickListener {
            startActivity(Intent(this, MainActivity15::class.java))
        }

        val ivHome = findViewById<ImageView>(R.id.home)
        ivHome.setOnClickListener {
            startActivity(Intent(this, MainActivity5::class.java))
            finish()
        }
    }
}