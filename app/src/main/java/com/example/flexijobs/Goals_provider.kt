package com.example.flexijobs

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.card.MaterialCardView

class Goals_provider : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_goals_provider)

        // Apply system bars padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.providerGoalsPage)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Buttons
        val btnProvider = findViewById<MaterialCardView>(R.id.btnProvider)
        val btnSeeker = findViewById<MaterialCardView>(R.id.btnSeeker)

        // Click Seeker → open Seeker page
        btnSeeker.setOnClickListener {
            val intent = Intent(this, Goals_seeker::class.java)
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
