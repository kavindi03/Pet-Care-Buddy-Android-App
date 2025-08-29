package com.example.petcarebuddy

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContentView(R.layout.activity_register)

		// Find views
		val nameInput = findViewById<TextInputEditText>(R.id.inputName)
		val emailInput = findViewById<TextInputEditText>(R.id.inputEmail)
		val passwordInput = findViewById<TextInputEditText>(R.id.inputPassword)
		val confirmPasswordInput = findViewById<TextInputEditText>(R.id.inputConfirmPassword)
		val btnRegister = findViewById<MaterialButton>(R.id.btnRegister)
		val goToLogin = findViewById<TextView>(R.id.goToLogin)

		// Navigate to Login page
		goToLogin.setOnClickListener {
			startActivity(Intent(this, LoginActivity::class.java))
		}

		// Register button click
		btnRegister.setOnClickListener {
			// TODO: Add real registration logic (e.g., save user data in database)
			Toast.makeText(this, "Registration Successful! Please login.", Toast.LENGTH_SHORT).show()

			// Navigate to LoginActivity
			startActivity(Intent(this, LoginActivity::class.java))
			finish()
		}
	}
}
