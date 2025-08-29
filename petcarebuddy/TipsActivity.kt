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

class TipsActivity : AppCompatActivity() {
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
            val headerLayout = LinearLayout(this@TipsActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(32, 32, 32, 32)
                gravity = Gravity.CENTER
            }
            
            val icon = TextView(this@TipsActivity).apply {
                text = "💡"
                textSize = 48f
                gravity = Gravity.CENTER
                setPadding(0, 0, 0, 16)
            }
            
            val title = TextView(this@TipsActivity).apply {
                text = "Pet Care Tips"
                textSize = 28f
                setTextColor(Color.parseColor("#2C3E50"))
                gravity = Gravity.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 0, 8)
            }
            
            val subtitle = TextView(this@TipsActivity).apply {
                text = "Expert advice for happy and healthy pets"
                textSize = 16f
                setTextColor(Color.parseColor("#7F8C8D"))
                gravity = Gravity.CENTER
            }
            
            headerLayout.addView(icon)
            headerLayout.addView(title)
            headerLayout.addView(subtitle)
            addView(headerLayout)
        }
        
        // Daily Care Tips section
        val dailyCareCard = createStyledCard().apply {
            val careLayout = LinearLayout(this@TipsActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 24, 24, 24)
            }
            
            val careTitle = TextView(this@TipsActivity).apply {
                text = "🌟 Daily Care Essentials"
                textSize = 22f
                setTextColor(Color.parseColor("#2C3E50"))
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 0, 16)
            }
            
            val dailyTips = listOf(
                "🥛 Fresh water should always be available",
                "🍖 Feed high-quality, age-appropriate food",
                "🚶 Daily exercise keeps pets healthy and happy",
                "🧼 Regular grooming prevents health issues",
                "❤️ Spend quality time bonding with your pet",
                "🛏️ Provide a comfortable sleeping area"
            )
            
            careLayout.addView(careTitle)
            
            dailyTips.forEach { tip ->
                careLayout.addView(TextView(this@TipsActivity).apply {
                    text = tip
                    textSize = 16f
                    setTextColor(Color.parseColor("#34495E"))
                    setPadding(16, 12, 16, 12)
                    background = createTipItemBackground()
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        setMargins(0, 0, 0, 8)
                    }
                })
            }
            
            addView(careLayout)
        }
        
        // Health Tips section
        val healthCard = createStyledCard().apply {
            val healthLayout = LinearLayout(this@TipsActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 24, 24, 24)
            }
            
            val healthTitle = TextView(this@TipsActivity).apply {
                text = "🏥 Health and Wellness"
                textSize = 22f
                setTextColor(Color.parseColor("#2C3E50"))
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 0, 16)
            }
            
            val healthTips = listOf(
                "💉 Keep vaccinations up to date",
                "🦷 Regular dental care prevents disease",
                "👁️ Watch for changes in behavior or appetite",
                "🌡️ Monitor your pet's temperature regularly",
                "🔍 Schedule annual health checkups"
            )
            
            healthLayout.addView(healthTitle)
            
            healthTips.forEach { tip ->
                healthLayout.addView(TextView(this@TipsActivity).apply {
                    text = tip
                    textSize = 16f
                    setTextColor(Color.parseColor("#34495E"))
                    setPadding(16, 12, 16, 12)
                    background = createHealthTipBackground()
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        setMargins(0, 0, 0, 8)
                    }
                })
            }
            
            addView(healthLayout)
        }
        
        // Emergency Tips section
        val emergencyCard = createStyledCard().apply {
            val emergencyLayout = LinearLayout(this@TipsActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 24, 24, 24)
            }
            
            val emergencyTitle = TextView(this@TipsActivity).apply {
                text = "🚨 Emergency Preparedness"
                textSize = 22f
                setTextColor(Color.parseColor("#E74C3C"))
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 0, 16)
            }
            
            val emergencyInfo = TextView(this@TipsActivity).apply {
                text = "Always have your vet's emergency contact ready. Know the signs of distress in your pet and act quickly when needed. Keep a first aid kit specifically for pets."
                textSize = 16f
                setTextColor(Color.parseColor("#C0392B"))
                background = createEmergencyBackground()
                setPadding(20, 16, 20, 16)
                lineHeight = (textSize * 1.4f).toInt()
            }
            
            emergencyLayout.addView(emergencyTitle)
            emergencyLayout.addView(emergencyInfo)
            addView(emergencyLayout)
        }
        
        // Beautiful back button
        val backButton = Button(this).apply {
            text = "← Back to Home"
            textSize = 18f
            setTextColor(Color.WHITE)
            background = createButtonBackground()
            setPadding(32, 20, 32, 20)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 24, 0, 0)
            }
            
            setOnClickListener {
                val intent = Intent(this@TipsActivity, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                }
                startActivity(intent)
                finish()
            }
        }
        
        // Add spacing between cards
        val spacing = 16
        contentLayout.addView(headerCard)
        contentLayout.addView(createSpacer(spacing))
        contentLayout.addView(dailyCareCard)
        contentLayout.addView(createSpacer(spacing))
        contentLayout.addView(healthCard)
        contentLayout.addView(createSpacer(spacing))
        contentLayout.addView(emergencyCard)
        contentLayout.addView(backButton)
        
        scrollView.addView(contentLayout)
        mainLayout.addView(scrollView)
        setContentView(mainLayout)
    }
    
    private fun createGradientBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM
            colors = intArrayOf(
                Color.parseColor("#E8F5E8"),
                Color.parseColor("#F0FFF0"),
                Color.parseColor("#E8F5E8")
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
    
    private fun createTipItemBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 12f
            setColor(Color.parseColor("#E8F4FD"))
            setStroke(2, Color.parseColor("#D1E7DD"))
        }
    }
    
    private fun createHealthTipBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 12f
            setColor(Color.parseColor("#FFF3E0"))
            setStroke(2, Color.parseColor("#FFE0B2"))
        }
    }
    
    private fun createEmergencyBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 12f
            setColor(Color.parseColor("#FFEBEE"))
            setStroke(2, Color.parseColor("#FFCDD2"))
        }
    }
    
    private fun createButtonBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT
            colors = intArrayOf(
                Color.parseColor("#4CAF50"),
                Color.parseColor("#45A049")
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
