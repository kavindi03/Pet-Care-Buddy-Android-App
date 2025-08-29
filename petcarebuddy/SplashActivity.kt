package com.example.petcarebuddy

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_new)

        // Find root layout safely
        val rootLayout = findViewById<ConstraintLayout>(R.id.rootLayout)

        // Delay navigation safely
        rootLayout?.postDelayed({
            // Start WelcomeOneActivity instead of MainActivity for proper flow
            val intent = Intent(this@SplashActivity, WelcomeOneActivity::class.java)
            startActivity(intent)
            finish() // Close SplashActivity
        }, 2000) // 2 seconds
    }
}
