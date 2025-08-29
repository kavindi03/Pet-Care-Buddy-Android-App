package com.example.petcarebuddy

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat

class VetActivity : AppCompatActivity() {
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
            val headerLayout = LinearLayout(this@VetActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(32, 32, 32, 32)
                gravity = Gravity.CENTER
            }
            
            val icon = TextView(this@VetActivity).apply {
                text = "🩺"
                textSize = 48f
                gravity = Gravity.CENTER
                setPadding(0, 0, 0, 16)
            }
            
            val title = TextView(this@VetActivity).apply {
                text = "🏥 Veterinary Services 🏥"
                textSize = 32f
                setTextColor(ContextCompat.getColor(this@VetActivity, R.color.primaryColor))
                gravity = Gravity.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(16, 12, 16, 12)
                background = createTitleBackground()
            }
            
            val subtitle = TextView(this@VetActivity).apply {
                text = "✨ Professional healthcare for your beloved pets ✨"
                textSize = 17f
                setTextColor(ContextCompat.getColor(this@VetActivity, R.color.textColorLight))
                gravity = Gravity.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
            }
            
            headerLayout.addView(icon)
            headerLayout.addView(title)
            headerLayout.addView(subtitle)
            addView(headerLayout)
        }
        
        // Services section
        val servicesCard = createStyledCard().apply {
            val servicesLayout = LinearLayout(this@VetActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 24, 24, 24)
            }
            
            val servicesTitle = TextView(this@VetActivity).apply {
                text = "🏥 Our Services"
                textSize = 22f
                setTextColor(ContextCompat.getColor(this@VetActivity, R.color.primaryColor))
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 0, 16)
            }
            
            val services = listOf(
                "💉 Vaccinations & Immunizations" to R.drawable.ic_stethoscope,
                "🔍 Health Checkups & Diagnostics" to R.drawable.ic_search, 
                "🦷 Dental Care & Cleaning" to R.drawable.ic_pets,
                "🚨 Emergency Medical Care" to R.drawable.ic_emergency,
                "💊 Medication & Treatment Plans" to R.drawable.pet_medicine,
                "🏥 Surgical Procedures" to R.drawable.ic_help
            )
            
            servicesLayout.addView(servicesTitle)
            
            services.forEach { (serviceText, iconRes) ->
                val serviceCard = CardView(this@VetActivity).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        setMargins(0, 0, 0, 12)
                    }
                    radius = 12f
                    cardElevation = 6f
                    setCardBackgroundColor(Color.WHITE)
                }
                
                val serviceLayout = LinearLayout(this@VetActivity).apply {
                    orientation = LinearLayout.HORIZONTAL
                    setPadding(20, 16, 20, 16)
                    gravity = Gravity.CENTER_VERTICAL
                }
                
                val serviceIcon = ImageView(this@VetActivity).apply {
                    setImageResource(iconRes)
                    layoutParams = LinearLayout.LayoutParams(40, 40)
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    setPadding(0, 0, 16, 0)
                }
                
                val serviceItem = TextView(this@VetActivity).apply {
                    text = serviceText
                    textSize = 16f
                    setTextColor(ContextCompat.getColor(this@VetActivity, R.color.textColorDark))
                    typeface = android.graphics.Typeface.DEFAULT_BOLD
                    layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
                }
                
                serviceLayout.addView(serviceIcon)
                serviceLayout.addView(serviceItem)
                serviceCard.addView(serviceLayout)
                servicesLayout.addView(serviceCard)
            }
            
            addView(servicesLayout)
        }
        
        // Contact section
        val contactCard = createStyledCard().apply {
            val contactLayout = LinearLayout(this@VetActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 24, 24, 24)
            }
            
            val contactTitle = TextView(this@VetActivity).apply {
                text = "🚨 Emergency Contact 🚨"
                textSize = 24f
                setTextColor(ContextCompat.getColor(this@VetActivity, R.color.primaryColor))
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(16, 12, 16, 16)
                background = createSectionTitleBackground()
                gravity = Gravity.CENTER
            }
            
            val emergencyCard = CardView(this@VetActivity).apply {
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(0, 16, 0, 0)
                }
                radius = 15f
                cardElevation = 8f
                setCardBackgroundColor(Color.parseColor("#FFEBEE"))
            }
            
            val emergencyLayout = LinearLayout(this@VetActivity).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(20, 20, 20, 20)
                gravity = Gravity.CENTER_VERTICAL
            }
            
            val emergencyIcon = ImageView(this@VetActivity).apply {
                setImageResource(R.drawable.ic_phone)
                layoutParams = LinearLayout.LayoutParams(50, 50)
                scaleType = ImageView.ScaleType.CENTER_CROP
                setPadding(0, 0, 16, 0)
            }
            
            val emergencyInfo = TextView(this@VetActivity).apply {
                text = "24/7 Emergency Hotline\n📱 +1 (555) VET-HELP\n🏥 Downtown Animal Hospital"
                textSize = 16f
                setTextColor(Color.parseColor("#E74C3C"))
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            }
            
            emergencyLayout.addView(emergencyIcon)
            emergencyLayout.addView(emergencyInfo)
            emergencyCard.addView(emergencyLayout)
            
            contactLayout.addView(contactTitle)
            contactLayout.addView(emergencyCard)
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
                val intent = Intent(this@VetActivity, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                startActivity(intent)
                finish()
            }
        }
        
        // Add spacing between cards
        val spacing = 16
        contentLayout.addView(headerCard)
        contentLayout.addView(createSpacer(spacing))
        contentLayout.addView(servicesCard)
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
                ContextCompat.getColor(this@VetActivity, R.color.primaryLightColor),
                ContextCompat.getColor(this@VetActivity, R.color.creamBackground),
                ContextCompat.getColor(this@VetActivity, R.color.primaryLightColor)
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
    
    private fun createServiceItemBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 12f
            setColor(ContextCompat.getColor(this@VetActivity, R.color.secondaryAlt))
            setStroke(2, ContextCompat.getColor(this@VetActivity, R.color.accentColor))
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
                ContextCompat.getColor(this@VetActivity, R.color.primaryColor),
                ContextCompat.getColor(this@VetActivity, R.color.primaryDarkColor)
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
    
    private fun createTitleBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT
            colors = intArrayOf(
                ContextCompat.getColor(this@VetActivity, R.color.primaryLightColor),
                ContextCompat.getColor(this@VetActivity, R.color.accentColor)
            )
            cornerRadius = 20f
        }
    }
    
    private fun createSectionTitleBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT
            colors = intArrayOf(
                ContextCompat.getColor(this@VetActivity, R.color.highlightSoft),
                ContextCompat.getColor(this@VetActivity, R.color.creamBackground)
            )
            cornerRadius = 15f
        }
    }
}
