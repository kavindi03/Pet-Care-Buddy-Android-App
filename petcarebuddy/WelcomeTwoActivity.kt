package com.example.petcarebuddy

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class WelcomeTwoActivity : AppCompatActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContentView(R.layout.activity_welcome_two)

		// Navigate to LoginActivity when Get Started button is clicked
		findViewById<MaterialButton>(R.id.btnGetStarted).setOnClickListener {
			val intent = Intent(this@WelcomeTwoActivity, LoginActivity::class.java)
			startActivity(intent)
			finish() // Finish welcome screens so user can't go back to them
		}

		// Optional: add more clickable elements here if needed
	}
}
