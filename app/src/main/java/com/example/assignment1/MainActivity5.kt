package com.example.assignment1

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity5 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main5)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val ivFriend = findViewById<ImageView>(R.id.ivFriendStory)
        ivFriend.setOnClickListener {
            val intent = Intent(this, MainActivity19::class.java)
            startActivity(intent)

        }

        val ivFriend2 = findViewById<ImageView>(R.id.ivFriendStory2)
        ivFriend2.setOnClickListener {
            val intent = Intent(this, MainActivity19::class.java)
            startActivity(intent)

        }

        val ivFriend3 = findViewById<ImageView>(R.id.ivFriendStory3)
        ivFriend3.setOnClickListener {
            val intent = Intent(this, MainActivity19::class.java)
            startActivity(intent)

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

        val ivMessage = findViewById<ImageView>(R.id.ivMessages)
        ivMessage.setOnClickListener {
            val intent = Intent(this, MainActivity8::class.java)
            startActivity(intent)
        }

        val ivCamera = findViewById<ImageView>(R.id.ivCamera)
        ivCamera.setOnClickListener {
            val intent = Intent(this, MainActivity18::class.java)
            startActivity(intent)
        }
        val ivStory = findViewById<ImageView>(R.id.ivStory)
        ivStory.setOnClickListener {
            val intent = Intent(this, MainActivity20::class.java)
            startActivity(intent)

        }













    }
}