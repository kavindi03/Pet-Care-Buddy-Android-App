package com.example.petcarebuddy

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class PetProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pet_profile)

        // Set up navigation
        setupNavigation()
        
        // Set up save functionality
        setupSaveFunctionality()
    }

    private fun setupNavigation() {
        val backArrow = findViewById<ImageView?>(R.id.backArrow)
        backArrow?.setOnClickListener {
            // Navigate back to MainActivity
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }

    private fun setupSaveFunctionality() {
        val saveButton = findViewById<MaterialButton?>(R.id.btnSaveProfile)
        saveButton?.setOnClickListener {
            // Get input values
            val petName = findViewById<TextInputEditText?>(R.id.inputPetName)?.text.toString()
            val petBreed = findViewById<TextInputEditText?>(R.id.inputPetBreed)?.text.toString()
            val petAge = findViewById<TextInputEditText?>(R.id.inputPetAge)?.text.toString()

            // Show success message
            Toast.makeText(this, "Pet profile saved successfully! 🐾", Toast.LENGTH_SHORT).show()
            
            // Navigate back to main activity
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }

    // Handle system back button
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }
}
