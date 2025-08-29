package com.example.petcarebuddy

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContentView(R.layout.activity_login)


		val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)
		val goToRegister = findViewById<TextView>(R.id.goToRegister)

		// Navigate to Register page
		goToRegister.setOnClickListener {
			startActivity(Intent(this, RegisterActivity::class.java))
		}

		// Login button click
		btnLogin.setOnClickListener {
			// Navigate to MainActivity and clear the back stack
			val intent = Intent(this, MainActivity::class.java)
			intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
			startActivity(intent)
			finish()
		}
	}
}
