package com.example.petcarebuddy

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class WelcomeOneActivity : AppCompatActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContentView(R.layout.activity_welcome_one)

		// Navigate to WelcomeTwoActivity when Next button is clicked
		findViewById<MaterialButton>(R.id.btnNext).setOnClickListener {
			val intent = Intent(this@WelcomeOneActivity, WelcomeTwoActivity::class.java)
			startActivity(intent)
		}

		// TODO: Add more buttons or clickable items if needed to navigate to other pages
	}
}
