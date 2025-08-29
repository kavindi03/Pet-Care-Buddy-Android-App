package com.example.petcarebuddy

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Create beautiful gradient background
        val mainLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = createGradientBackground()
        }
        
        val scrollView = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
            )
        }
        
        val contentLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 40, 24, 24)
        }
        
        // Header with beautiful styling
        val headerCard = createStyledCard().apply {
            val headerLayout = LinearLayout(this@AboutActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(32, 32, 32, 32)
                gravity = Gravity.CENTER
            }
            
            val icon = TextView(this@AboutActivity).apply {
                text = "🐾"
                textSize = 48f
                gravity = Gravity.CENTER
                setPadding(0, 0, 0, 16)
            }
            
            val title = TextView(this@AboutActivity).apply {
                text = "PetCare Buddy"
                textSize = 28f
                setTextColor(Color.parseColor("#2C3E50"))
                gravity = Gravity.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 0, 8)
            }
            
            val subtitle = TextView(this@AboutActivity).apply {
                text = "Your comprehensive pet care companion"
                textSize = 16f
                setTextColor(Color.parseColor("#7F8C8D"))
                gravity = Gravity.CENTER
            }
            
            val version = TextView(this@AboutActivity).apply {
                text = "Version 1.0.0"
                textSize = 14f
                setTextColor(Color.parseColor("#95A5A6"))
                gravity = Gravity.CENTER
                setPadding(0, 8, 0, 0)
            }
            
            headerLayout.addView(icon)
            headerLayout.addView(title)
            headerLayout.addView(subtitle)
            headerLayout.addView(version)
            addView(headerLayout)
        }
        
        // Features section
        val featuresCard = createStyledCard().apply {
            val featuresLayout = LinearLayout(this@AboutActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 24, 24, 24)
            }
            
            val featuresTitle = TextView(this@AboutActivity).apply {
                text = "✨ Key Features"
                textSize = 22f
                setTextColor(Color.parseColor("#2C3E50"))
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 0, 16)
            }
            
            val features = listOf(
                "📋 Complete pet profile management",
                "📸 Beautiful photo gallery for memories",
                "🩺 Veterinary appointment scheduling",
                "⏰ Smart care reminders and alerts",
                "💡 Expert health tips and advice",
                "📱 User-friendly mobile interface"
            )
            
            featuresLayout.addView(featuresTitle)
            
            features.forEach { feature ->
                val featureItem = TextView(this@AboutActivity).apply {
                    text = feature
                    textSize = 16f
                    setTextColor(Color.parseColor("#34495E"))
                    setPadding(16, 12, 16, 12)
                    background = createFeatureItemBackground()
                    val params = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    )
                    params.setMargins(0, 0, 0, 8)
                    layoutParams = params
                }
                featuresLayout.addView(featureItem)
            }
            
            addView(featuresLayout)
        }
        
        // Mission section
        val missionCard = createStyledCard().apply {
            val missionLayout = LinearLayout(this@AboutActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 24, 24, 24)
            }
            
            val missionTitle = TextView(this@AboutActivity).apply {
                text = "🎯 Our Mission"
                textSize = 22f
                setTextColor(Color.parseColor("#2C3E50"))
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 0, 16)
            }
            
            val missionContent = TextView(this@AboutActivity).apply {
                text = "To help pet owners provide the best possible care for their beloved companions through innovative technology and expert guidance. Every pet deserves a healthy, happy life!"
                textSize = 16f
                setTextColor(Color.parseColor("#34495E"))
                background = createMissionBackground()
                setPadding(20, 16, 20, 16)
                lineHeight = (textSize * 1.4f).toInt()
            }
            
            missionLayout.addView(missionTitle)
            missionLayout.addView(missionContent)
            addView(missionLayout)
        }
        
        // Contact section
        val contactCard = createStyledCard().apply {
            val contactLayout = LinearLayout(this@AboutActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 24, 24, 24)
            }
            
            val contactTitle = TextView(this@AboutActivity).apply {
                text = "📞 Get in Touch"
                textSize = 22f
                setTextColor(Color.parseColor("#2C3E50"))
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 0, 16)
            }
            
            val contactInfo = TextView(this@AboutActivity).apply {
                text = "📧 support@petcarebuddy.com\n🌐 www.petcarebuddy.com\n📱 Follow us on social media for tips!"
                textSize = 16f
                setTextColor(Color.parseColor("#3498DB"))
                background = createContactBackground()
                setPadding(20, 16, 20, 16)
                typeface = android.graphics.Typeface.DEFAULT_BOLD
            }
            
            contactLayout.addView(contactTitle)
            contactLayout.addView(contactInfo)
            addView(contactLayout)
        }
        
        // Beautiful back button
        val backButton = Button(this).apply {
            text = "← Back to Home"
            textSize = 18f
            setTextColor(Color.WHITE)
            background = createButtonBackground()
            setPadding(32, 20, 32, 20)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 24, 0, 0)
            layoutParams = params
            
            setOnClickListener {
                val intent = Intent(this@AboutActivity, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                startActivity(intent)
                finish()
            }
        }
        
        // Add spacing between cards
        val spacing = 16
        contentLayout.addView(headerCard)
        contentLayout.addView(createSpacer(spacing))
        contentLayout.addView(featuresCard)
        contentLayout.addView(createSpacer(spacing))
        contentLayout.addView(missionCard)
        contentLayout.addView(createSpacer(spacing))
        contentLayout.addView(contactCard)
        contentLayout.addView(backButton)
        
        scrollView.addView(contentLayout)
        mainLayout.addView(scrollView)
        setContentView(mainLayout)
    }
    
    private fun createGradientBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM
            colors = intArrayOf(
                Color.parseColor("#F0F4FF"),
                Color.parseColor("#F8FAFF"),
                Color.parseColor("#F0F4FF")
            )
        }
    }
    
    private fun createStyledCard(): CardView {
        return CardView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            radius = 16f
            cardElevation = 8f
            setCardBackgroundColor(Color.WHITE)
        }
    }
    
    private fun createFeatureItemBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 12f
            setColor(Color.parseColor("#E8F4FD"))
            setStroke(2, Color.parseColor("#D1E7DD"))
        }
    }
    
    private fun createMissionBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 12f
            setColor(Color.parseColor("#FFF3CD"))
            setStroke(2, Color.parseColor("#FFEAA7"))
        }
    }
    
    private fun createContactBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 12f
            setColor(Color.parseColor("#E7F3FF"))
            setStroke(2, Color.parseColor("#B3D9FF"))
        }
    }
    
    private fun createButtonBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT
            colors = intArrayOf(
                Color.parseColor("#3498DB"),
                Color.parseColor("#2980B9")
            )
            cornerRadius = 25f
        }
    }
    
    private fun createSpacer(height: Int): TextView {
        return TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                height
            )
        }
    }
}
