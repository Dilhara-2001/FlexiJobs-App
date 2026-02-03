package com.example.flexijobs

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Profile : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)

        // Handle system insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.ProfilePage)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Navigate to Edit_profile page
        val nextPageBtn6 = findViewById<TextView>(R.id.btnEditProfile)
        nextPageBtn6.setOnClickListener {
            val intent = Intent(this, Edit_profile::class.java)
            startActivity(intent)
        }
        // Navigate to Edit_profile page
        val nextPageBtn7 = findViewById<TextView>(R.id.btnLogout)
        nextPageBtn7.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }
        //Navigate to Profile page
        val nextPageBtn = findViewById<View>(R.id.nav_profile)
        nextPageBtn.setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
        }
        // Navigate to Category page
        val nextPageBtn2 = findViewById<View>(R.id.nav_category)
        nextPageBtn2.setOnClickListener {
            val intent = Intent(this, Category::class.java)
            startActivity(intent)
        }
        // Navigate to home page
        val nextPageBtn5 = findViewById<View>(R.id.nav_home)
        nextPageBtn5.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        //Navigate to Goals page
        val nextPageBtn3 = findViewById<View>(R.id.nav_goals)
        nextPageBtn3.setOnClickListener {
            val intent = Intent(this, Goals_seeker::class.java)
            startActivity(intent)
        }
    }
}
