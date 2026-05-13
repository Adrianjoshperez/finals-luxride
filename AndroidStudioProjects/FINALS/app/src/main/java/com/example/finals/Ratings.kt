package com.example.finals

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.enableEdgeToEdge
import com.google.android.material.button.MaterialButton

class Ratings : AppCompatActivity() {

    // ── Data ──────────────────────────────────────────────────────────────
    data class Review(
        val name: String,
        val date: String,
        val rating: Float,
        val comment: String,
        val avatarInitial: String
    )

    private val reviews = mutableListOf(
        Review("Maria Santos",   "June 10, 2025", 5.0f, "Very professional driver! The car was clean and he arrived on time. Highly recommend!", "M"),
        Review("Juan dela Cruz", "June 8, 2025",  4.5f, "Great ride overall. Driver was polite and drove safely. Would book again.",            "J"),
        Review("Ana Reyes",      "June 5, 2025",  5.0f, "Excellent service! Driver helped with my luggage and was very courteous.",            "A"),
        Review("Carlo Mendoza",  "June 1, 2025",  4.0f, "Good experience. Comfortable ride but arrived a few minutes late.",                   "C")
    )

    // ── Views ─────────────────────────────────────────────────────────────
    private lateinit var tvOverallRating: TextView
    private lateinit var tvReviewCountHeader: TextView
    private lateinit var reviewsContainer: LinearLayout
    private lateinit var fabWriteReview: Button
    private lateinit var toolbar: Toolbar

    // ── Lifecycle ─────────────────────────────────────────────────────────
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ratings)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        bindViews()
        setupToolbar()
        renderReviews()
        setupWriteReview()
    }

    // ── Bind ──────────────────────────────────────────────────────────────
    private fun bindViews() {
        tvOverallRating     = findViewById(R.id.tvOverallRating)
        tvReviewCountHeader = findViewById(R.id.tvReviewCountHeader)
        reviewsContainer    = findViewById(R.id.reviewsContainer)
        fabWriteReview      = findViewById(R.id.fabWriteReview)
        toolbar             = findViewById(R.id.toolbarRatings)
    }

    // ── Toolbar ───────────────────────────────────────────────────────────
    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    // ── Render ────────────────────────────────────────────────────────────
    private fun renderReviews() {
        updateSummary()
        reviewsContainer.removeAllViews()
        reviews.forEach { review ->
            reviewsContainer.addView(buildReviewCard(review))
        }
    }

    private fun updateSummary() {
        val avg = if (reviews.isEmpty()) 0f
        else reviews.map { it.rating }.average().toFloat()

        tvOverallRating.text     = String.format("%.1f", avg)
        tvReviewCountHeader.text = "${reviews.size} review${if (reviews.size != 1) "s" else ""}"
    }

    // ── Build review card programmatically ────────────────────────────────
    private fun buildReviewCard(review: Review): View {
        val dp = resources.displayMetrics.density

        // Root card container
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(
                (16 * dp).toInt(), (16 * dp).toInt(),
                (16 * dp).toInt(), (16 * dp).toInt()
            )
            background = androidx.core.content.ContextCompat.getDrawable(
                this@Ratings, R.drawable.bg_review_card
            )
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.bottomMargin = (12 * dp).toInt()
            layoutParams = lp
        }

        // Top row: avatar + name/date + stars
        val topRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.CENTER_VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        // Avatar circle
        val avatar = TextView(this).apply {
            text = review.avatarInitial
            textSize = 16f
            setTextColor(Color.parseColor("#0A0A0A"))
            gravity = android.view.Gravity.CENTER
            background = androidx.core.content.ContextCompat.getDrawable(
                this@Ratings, R.drawable.bg_avatar_circle
            )
            val size = (42 * dp).toInt()
            layoutParams = LinearLayout.LayoutParams(size, size).also {
                it.marginEnd = (12 * dp).toInt()
            }
        }

        // Name + date column
        val nameCol = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }

        val tvName = TextView(this).apply {
            text = review.name
            textSize = 14f
            setTextColor(Color.parseColor("#F5F0E8"))
            setTypeface(null, android.graphics.Typeface.BOLD)
        }

        val tvDate = TextView(this).apply {
            text = review.date
            textSize = 11f
            setTextColor(Color.parseColor("#888888"))
        }

        nameCol.addView(tvName)
        nameCol.addView(tvDate)

        // Star rating text
        val tvStars = TextView(this).apply {
            text = buildStarString(review.rating)
            textSize = 13f
        }

        topRow.addView(avatar)
        topRow.addView(nameCol)
        topRow.addView(tvStars)

        // Comment
        val tvComment = TextView(this).apply {
            text = review.comment
            textSize = 13f
            setTextColor(Color.parseColor("#CCCCCC"))
            setPadding(0, (10 * dp).toInt(), 0, 0)
            setLineSpacing(0f, 1.4f)
        }

        card.addView(topRow)
        card.addView(tvComment)
        return card
    }

    private fun buildStarString(rating: Float): String {
        val full  = rating.toInt()
        val half  = if (rating - full >= 0.5f) 1 else 0
        val empty = 5 - full - half
        return "★".repeat(full) + (if (half == 1) "½" else "") + "☆".repeat(empty)
    }

    // ── Write Review Dialog ───────────────────────────────────────────────
    private fun setupWriteReview() {
        fabWriteReview.setOnClickListener { showWriteReviewDialog() }
    }

    private fun showWriteReviewDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val dp = resources.displayMetrics.density

        // Dialog root
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#1A1A1A"))
            setPadding(
                (24 * dp).toInt(), (28 * dp).toInt(),
                (24 * dp).toInt(), (24 * dp).toInt()
            )
        }

        // Title
        val tvTitle = TextView(this).apply {
            text = "WRITE A REVIEW"
            textSize = 14f
            setTextColor(Color.parseColor("#C8A84B"))
            setTypeface(null, android.graphics.Typeface.BOLD)
            letterSpacing = 0.12f
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).also { it.bottomMargin = (20 * dp).toInt() }
        }

        // Name field
        val etName = EditText(this).apply {
            hint = "Your name"
            setHintTextColor(Color.parseColor("#666666"))
            setTextColor(Color.parseColor("#F5F0E8"))
            textSize = 14f
            setPadding(
                (14 * dp).toInt(), (12 * dp).toInt(),
                (14 * dp).toInt(), (12 * dp).toInt()
            )
            setBackgroundColor(Color.parseColor("#2A2A2A"))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).also { it.bottomMargin = (12 * dp).toInt() }
        }

        // Rating label
        val tvRatingLabel = TextView(this).apply {
            text = "Rating"
            textSize = 12f
            setTextColor(Color.parseColor("#888888"))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).also { it.bottomMargin = (6 * dp).toInt() }
        }

        // Star rating row
        var selectedRating = 5
        val starButtons = mutableListOf<TextView>()

        val starRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).also { it.bottomMargin = (14 * dp).toInt() }
        }

        fun refreshStars() {
            starButtons.forEachIndexed { i, tv ->
                tv.setTextColor(
                    if (i < selectedRating) Color.parseColor("#C8A84B")
                    else Color.parseColor("#444444")
                )
            }
        }

        for (i in 1..5) {
            val star = TextView(this).apply {
                text = "★"
                textSize = 28f
                setTextColor(Color.parseColor("#C8A84B"))
                setPadding((4 * dp).toInt(), 0, (4 * dp).toInt(), 0)
                setOnClickListener {
                    selectedRating = i
                    refreshStars()
                }
            }
            starButtons.add(star)
            starRow.addView(star)
        }

        // Comment field
        val etComment = EditText(this).apply {
            hint = "Share your experience..."
            setHintTextColor(Color.parseColor("#666666"))
            setTextColor(Color.parseColor("#F5F0E8"))
            textSize = 13f
            minLines = 4
            maxLines = 6
            gravity = android.view.Gravity.TOP
            setPadding(
                (14 * dp).toInt(), (12 * dp).toInt(),
                (14 * dp).toInt(), (12 * dp).toInt()
            )
            setBackgroundColor(Color.parseColor("#2A2A2A"))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).also { it.bottomMargin = (20 * dp).toInt() }
        }

        // Action row
        val actionRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.END
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val btnCancel = Button(this).apply {
            text = "Cancel"
            setTextColor(Color.parseColor("#888888"))
            setBackgroundColor(Color.TRANSPARENT)
            textSize = 13f
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).also { it.marginEnd = (8 * dp).toInt() }
            setOnClickListener { dialog.dismiss() }
        }

        val btnSubmit = Button(this).apply {
            text = "Submit"
            setTextColor(Color.parseColor("#0A0A0A"))
            setBackgroundColor(Color.parseColor("#C8A84B"))
            textSize = 13f
            setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(
                (20 * dp).toInt(), 0,
                (20 * dp).toInt(), 0
            )
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                (44 * dp).toInt()
            )
            setOnClickListener {
                val name    = etName.text.toString().trim()
                val comment = etComment.text.toString().trim()

                if (name.isEmpty()) {
                    etName.error = "Please enter your name"
                    return@setOnClickListener
                }
                if (comment.isEmpty()) {
                    etComment.error = "Please write a comment"
                    return@setOnClickListener
                }

                val newReview = Review(
                    name    = name,
                    date    = getCurrentDate(),
                    rating  = selectedRating.toFloat(),
                    comment = comment,
                    avatarInitial = name.first().uppercaseChar().toString()
                )

                reviews.add(0, newReview)
                renderReviews()
                dialog.dismiss()
                Toast.makeText(this@Ratings, "Review submitted!", Toast.LENGTH_SHORT).show()
            }
        }

        actionRow.addView(btnCancel)
        actionRow.addView(btnSubmit)

        root.addView(tvTitle)
        root.addView(etName)
        root.addView(tvRatingLabel)
        root.addView(starRow)
        root.addView(etComment)
        root.addView(actionRow)

        dialog.setContentView(root)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.9).toInt(),
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        dialog.show()
    }

    private fun getCurrentDate(): String {
        val sdf = java.text.SimpleDateFormat("MMMM d, yyyy", java.util.Locale.getDefault())
        return sdf.format(java.util.Date())
    }
}