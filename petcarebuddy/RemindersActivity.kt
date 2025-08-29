package com.example.petcarebuddy

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RemindersActivity : AppCompatActivity() {

    private lateinit var container: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_reminders)
            android.util.Log.d("RemindersActivity", "RemindersActivity created successfully")
            
            // Set up navigation
            setupNavigation()
            
            // Set up reminder functionality
            setupReminderFunctionality()
        } catch (e: Exception) {
            android.util.Log.e("RemindersActivity", "Error in RemindersActivity onCreate: ${e.message}")
            e.printStackTrace()
            finish()
        }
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

    private fun setupReminderFunctionality() {
        try {
            container = findViewById(R.id.reminderContainer) ?: return

            val addBtn = findViewById<Button?>(R.id.btnAddReminder)
            addBtn?.setOnClickListener {
                try {
                    addNewReminder("Feed Pet", "Daily feeding time at 8:00 AM")
                    Toast.makeText(this, "Reminder added successfully! ⏰", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this, "Error adding reminder", Toast.LENGTH_SHORT).show()
                }
            }

            // Add some default reminders
            addNewReminder("Vet Appointment", "Annual checkup scheduled for next week")
            addNewReminder("Grooming", "Monthly grooming session")
            addNewReminder("Exercise", "Daily walk in the park")
        } catch (e: Exception) {
            println("Error setting up reminders: ${e.message}")
        }
    }

    private fun addNewReminder(title: String, desc: String) {
        try {
            // Inflate card layout
            val card = LayoutInflater.from(this).inflate(R.layout.reminder_card, container, false)

            // Set title & description safely
            card.findViewById<Button?>(R.id.cardTitle)?.text = title
            card.findViewById<Button?>(R.id.cardDesc)?.text = desc

            // Add to container
            container.addView(card)
        } catch (e: Exception) {
            println("Error adding reminder card: ${e.message}")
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
