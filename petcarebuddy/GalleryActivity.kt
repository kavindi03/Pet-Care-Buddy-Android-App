package com.example.petcarebuddy

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat

data class PetPost(
    val petName: String,
    val petType: String,
    val petAge: String,
    val description: String,
    val imageRes: Int,
    val profileImageRes: Int,
    val likes: Int,
    val comments: Int,
    val timeAgo: String
)

class GalleryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Create Instagram home feed layout
        val mainLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#FAFAFA"))
        }
        
        val scrollView = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
            )
        }
        
        val feedLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 80, 0, 8) // Top padding to avoid notification bar
        }
        
        // Back button moved inside content area
        val backButtonCard = CardView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(16, 0, 16, 16)
            }
            radius = 12f
            cardElevation = 4f
            setCardBackgroundColor(Color.WHITE)
        }
        
        val backButtonLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(16, 16, 16, 16)
            gravity = Gravity.CENTER_VERTICAL
        }
        
        val backBtn = Button(this).apply {
            text = "← Back to Home"
            textSize = 16f
            setTextColor(Color.WHITE)
            background = createBackButtonBackground()
            setPadding(24, 12, 24, 12)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            setOnClickListener {
                val intent = Intent(this@GalleryActivity, MainActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
            }
        }
        
        val appTitle = TextView(this).apply {
            text = "🐾 PetCare Feed"
            textSize = 20f
            setTextColor(Color.BLACK)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            gravity = Gravity.CENTER
        }
        
        backButtonLayout.addView(backBtn)
        backButtonLayout.addView(appTitle)
        backButtonCard.addView(backButtonLayout)
        feedLayout.addView(backButtonCard)
        
        // Create Instagram-style pet posts
        val petPosts = listOf(
            PetPost(
                "Buddy", "Golden Retriever", "3 years old",
                "Having the best time at the park today! 🐕 Love playing fetch and making new friends. Life is pawsome! #GoldenRetriever #ParkLife #HappyDog",
                R.drawable.dog, R.drawable.paw, 127, 23, "2h"
            ),
            PetPost(
                "Whiskers", "Persian Cat", "2 years old", 
                "Lazy Sunday vibes 😻 Nothing beats a good nap in my favorite sunny spot. Purring my way through the weekend! #PersianCat #SundayMood #CatLife",
                R.drawable.cat, R.drawable.paw, 89, 15, "4h"
            ),
            PetPost(
                "Fluffy", "Holland Lop Rabbit", "1 year old",
                "Carrot time! 🥕🐰 These orange treats are absolutely delicious. Mom always gets the best veggies for me! #BunnyLife #HealthyEating #CarrotLover",
                R.drawable.rabbit, R.drawable.paw, 156, 31, "6h"
            ),
            PetPost(
                "Charlie", "African Grey Parrot", "5 years old",
                "Look at my beautiful feathers! 🦜✨ Just had my grooming session and feeling fabulous. Ready to show off my colors! #ParrotLife #Beautiful #FeatherGoals",
                R.drawable.parrot, R.drawable.paw, 203, 45, "8h"
            ),
            PetPost(
                "Buddy", "Golden Retriever", "3 years old",
                "Beach day adventure! 🏖️🐕 Sand between my paws and ocean breeze in my fur. This is what happiness looks like! #BeachDog #Adventure #GoldenLife",
                R.drawable.dog, R.drawable.paw, 178, 38, "1d"
            )
        )
        
        petPosts.forEach { post ->
            feedLayout.addView(createInstagramPost(post))
            feedLayout.addView(createPostSpacer())
        }
        
        // Assemble the Instagram feed layout
        scrollView.addView(feedLayout)
        mainLayout.addView(scrollView)
        setContentView(mainLayout)
    }
    
    private fun createInstagramPost(post: PetPost): CardView {
        return CardView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            radius = 0f
            cardElevation = 0f
            setCardBackgroundColor(Color.WHITE)
            
            val postLayout = LinearLayout(this@GalleryActivity).apply {
                orientation = LinearLayout.VERTICAL
            }
            
            // Post header with pet profile
            val headerLayout = LinearLayout(this@GalleryActivity).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(16, 12, 16, 12)
                gravity = Gravity.CENTER_VERTICAL
            }
            
            val profileImage = ImageView(this@GalleryActivity).apply {
                setImageResource(post.profileImageRes)
                layoutParams = LinearLayout.LayoutParams(45, 45)
                scaleType = ImageView.ScaleType.FIT_CENTER
                adjustViewBounds = true
                background = createCircularBackground()
                setPadding(4, 4, 4, 4)
            }
            
            val petInfo = LinearLayout(this@GalleryActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(12, 0, 0, 0)
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            }
            
            val petName = TextView(this@GalleryActivity).apply {
                text = "${post.petName} • ${post.petType}"
                textSize = 16f
                setTextColor(Color.BLACK)
                typeface = android.graphics.Typeface.DEFAULT_BOLD
            }
            
            val petDetails = TextView(this@GalleryActivity).apply {
                text = "${post.petAge} • ${post.timeAgo}"
                textSize = 12f
                setTextColor(Color.GRAY)
            }
            
            val menuButton = TextView(this@GalleryActivity).apply {
                text = "⋯"
                textSize = 20f
                setTextColor(Color.BLACK)
                setPadding(16, 0, 0, 0)
            }
            
            petInfo.addView(petName)
            petInfo.addView(petDetails)
            headerLayout.addView(profileImage)
            headerLayout.addView(petInfo)
            headerLayout.addView(menuButton)
            
            // Main pet image - better scaling to show full pet face
            val petImage = ImageView(this@GalleryActivity).apply {
                setImageResource(post.imageRes)
                scaleType = ImageView.ScaleType.FIT_CENTER
                adjustViewBounds = true
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    450
                )
                setPadding(0, 8, 0, 8)
                setBackgroundColor(Color.WHITE)
            }
            
            // Action buttons (like, comment, share)
            val actionsLayout = LinearLayout(this@GalleryActivity).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(16, 8, 16, 8)
                gravity = Gravity.CENTER_VERTICAL
            }
            
            val likeButton = createActionButton("♥", post.likes.toString(), Color.parseColor("#E91E63"))
            val commentButton = createActionButton("💬", post.comments.toString(), Color.GRAY)
            val shareButton = createActionButton("📤", "", Color.GRAY)
            
            actionsLayout.addView(likeButton)
            actionsLayout.addView(commentButton)
            actionsLayout.addView(shareButton)
            
            // Likes count
            val likesText = TextView(this@GalleryActivity).apply {
                text = "${post.likes} likes"
                textSize = 14f
                setTextColor(Color.BLACK)
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(16, 0, 16, 4)
            }
            
            // Pet description/caption
            val descriptionLayout = LinearLayout(this@GalleryActivity).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(16, 0, 16, 8)
            }
            
            val petNameInCaption = TextView(this@GalleryActivity).apply {
                text = post.petName
                textSize = 14f
                setTextColor(Color.BLACK)
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setPadding(0, 0, 8, 0)
            }
            
            val description = TextView(this@GalleryActivity).apply {
                text = post.description
                textSize = 14f
                setTextColor(Color.BLACK)
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            }
            
            descriptionLayout.addView(petNameInCaption)
            descriptionLayout.addView(description)
            
            // View comments
            val viewCommentsText = TextView(this@GalleryActivity).apply {
                text = "View all ${post.comments} comments"
                textSize = 14f
                setTextColor(Color.GRAY)
                setPadding(16, 0, 16, 12)
            }
            
            postLayout.addView(headerLayout)
            postLayout.addView(petImage)
            postLayout.addView(actionsLayout)
            postLayout.addView(likesText)
            postLayout.addView(descriptionLayout)
            postLayout.addView(viewCommentsText)
            
            addView(postLayout)
        }
    }
    
    private fun createActionButton(icon: String, count: String, color: Int): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, 0, 24, 0)
            
            val iconView = TextView(this@GalleryActivity).apply {
                text = icon
                textSize = 20f
                setTextColor(color)
                setPadding(0, 0, if (count.isNotEmpty()) 8 else 0, 0)
            }
            
            addView(iconView)
            
            if (count.isNotEmpty()) {
                val countView = TextView(this@GalleryActivity).apply {
                    text = count
                    textSize = 14f
                    setTextColor(color)
                    typeface = android.graphics.Typeface.DEFAULT_BOLD
                }
                addView(countView)
            }
            
            setOnClickListener {
                // Handle action button clicks
                when (icon) {
                    "♥" -> {
                        // Handle like
                        iconView.setTextColor(if (color == Color.parseColor("#E91E63")) Color.GRAY else Color.parseColor("#E91E63"))
                    }
                    "💬" -> {
                        // Handle comment
                    }
                    "📤" -> {
                        // Handle share
                    }
                }
            }
        }
    }
    
    private fun createPostSpacer(): TextView {
        return TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                8
            )
            setBackgroundColor(Color.parseColor("#FAFAFA"))
        }
    }
    
    private fun createGradientBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM
            colors = intArrayOf(
                ContextCompat.getColor(this@GalleryActivity, R.color.primaryLightColor),
                ContextCompat.getColor(this@GalleryActivity, R.color.creamBackground),
                ContextCompat.getColor(this@GalleryActivity, R.color.highlightSoft)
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
    
    private fun createButtonBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT
            colors = intArrayOf(
                Color.parseColor("#FF9800"),
                Color.parseColor("#F57C00")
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
                ContextCompat.getColor(this@GalleryActivity, R.color.primaryLightColor),
                ContextCompat.getColor(this@GalleryActivity, R.color.accentColor)
            )
            cornerRadius = 20f
        }
    }
    
    private fun createSectionTitleBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT
            colors = intArrayOf(
                ContextCompat.getColor(this@GalleryActivity, R.color.highlightSoft),
                ContextCompat.getColor(this@GalleryActivity, R.color.creamBackground)
            )
            cornerRadius = 15f
        }
    }
    
    private fun createCircularBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(Color.parseColor("#E0E0E0"))
            setStroke(2, Color.parseColor("#CCCCCC"))
        }
    }
    
    private fun createInstagramItemBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            setColor(Color.parseColor("#F5F5F5"))
            setStroke(1, Color.parseColor("#E0E0E0"))
        }
    }
    
    private fun createDivider(): TextView {
        return TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                1
            )
            setBackgroundColor(Color.parseColor("#E0E0E0"))
        }
    }
    
    private fun createBackButtonBackground(): GradientDrawable {
        return GradientDrawable().apply {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT
            colors = intArrayOf(
                ContextCompat.getColor(this@GalleryActivity, R.color.primaryColor),
                ContextCompat.getColor(this@GalleryActivity, R.color.primaryDarkColor)
            )
            cornerRadius = 25f
        }
    }
    
    private fun createCompactBackButtonBackground(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 15f
            setColor(Color.parseColor("#F0F0F0"))
            setStroke(1, ContextCompat.getColor(this@GalleryActivity, R.color.primaryColor))
        }
    }
}
