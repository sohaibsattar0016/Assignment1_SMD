package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity22 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main21)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val ivSearch = findViewById<ImageView>(R.id.ivSearch)
        ivSearch.setOnClickListener {
            val intent = Intent(this, MainActivity6::class.java)
            startActivity(intent)
            finish()
        }



        val ivAdd = findViewById<ImageView>(R.id.ivAdd)
        ivAdd.setOnClickListener {
            val intent = Intent(this, MainActivity16::class.java)
            startActivity(intent)

        }



        val ivProfile = findViewById<ImageView>(R.id.ivProfile)
        ivProfile.setOnClickListener {
            val intent = Intent(this, MainActivity14::class.java)
            startActivity(intent)
            finish()
        }
        val ivHome = findViewById< ImageView>(R.id.ivHome)
        ivHome.setOnClickListener {
            val intent = Intent(this, MainActivity5::class.java)
            startActivity(intent)
            finish()
        }

        val btnFollow = findViewById<Button>(R.id.btnFollow)
        btnFollow.setOnClickListener {
            val intent = Intent(this, MainActivity23::class.java)
            startActivity(intent)
            finish()
        }

        val ivBack = findViewById<ImageView>(R.id.ivBack) // or use correct id, e.g. ivBack
        ivBack.setOnClickListener {
            finish() // closes Activity2, returns to Activity3
        }

        val ivNotification = findViewById<ImageView>(R.id.ivNotification)
        ivNotification.setOnClickListener {
            val intent = Intent(this, MainActivity11::class.java)
            startActivity(intent)
            finish()
        }

    }
}