package com.example.petcarebuddy

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Set up navigation for feature cards
        setupFeatureCardNavigation()
        
        // Set up bottom navigation
        setupBottomNavigation()
    }

    private fun setupFeatureCardNavigation() {
        // Pet Gallery Button -> GalleryActivity
        val galleryCard = findViewById<CardView>(R.id.btnGallery)
        galleryCard?.setOnClickListener {
            val intent = Intent(this, GalleryActivity::class.java)
            startActivity(intent)
        }

        // Vet Appointments Button -> VetActivity
        val vetCard = findViewById<CardView>(R.id.btnVet)
        vetCard?.setOnClickListener {
            val intent = Intent(this, VetActivity::class.java)
            startActivity(intent)
        }

        // Care Tips Button -> TipsActivity
        val tipsCard = findViewById<CardView>(R.id.btnTips)
        tipsCard?.setOnClickListener {
            val intent = Intent(this, TipsActivity::class.java)
            startActivity(intent)
        }

        // About App Button -> AboutActivity
        val aboutCard = findViewById<CardView>(R.id.btnAbout)
        aboutCard?.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }

        // Pet Profile Button -> PetProfileActivity
        val profileCard = findViewById<CardView>(R.id.btnProfile)
        profileCard?.setOnClickListener {
            val intent = Intent(this, PetProfileActivity::class.java)
            startActivity(intent)
        }

        // Reminders Button -> RemindersActivity
        val remindersCard = findViewById<CardView>(R.id.btnReminders)
        remindersCard?.setOnClickListener {
            val intent = Intent(this, RemindersActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupBottomNavigation() {
        val bottomNavigation = findViewById<BottomNavigationView?>(R.id.bottomNavigation)
        bottomNavigation?.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    true
                }
                R.id.navigation_search -> {
                    val intent = Intent(this, GalleryActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.navigation_add -> {
                    val intent = Intent(this, PetProfileActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.navigation_notifications -> {
                    val intent = Intent(this, RemindersActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.navigation_profile -> {
                    val intent = Intent(this, AboutActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> {
                    false
                }
            }
        }
    }
}
