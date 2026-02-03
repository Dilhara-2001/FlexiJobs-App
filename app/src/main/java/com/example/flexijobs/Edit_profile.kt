package com.example.flexijobs

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Edit_profile : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.EditProfilePage)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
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

        //Navigate to Goals page
        val nextPageBtn4 = findViewById<View>(R.id.btnSave)
        nextPageBtn4.setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
        }
    }
}