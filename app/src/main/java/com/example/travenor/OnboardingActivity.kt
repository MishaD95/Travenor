package com.example.travenor

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import androidx.viewpager2.widget.ViewPager2

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var indicatorsContainer: LinearLayout
    private lateinit var btnAction: AppCompatButton
    private lateinit var tvSkip: TextView
    private lateinit var onboardingItems: List<OnboardingItem>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)
        supportActionBar?.hide()

        viewPager = findViewById(R.id.viewPagerOnboarding)
        indicatorsContainer = findViewById(R.id.indicatorsContainer)
        btnAction = findViewById(R.id.btnOnboardingAction)
        tvSkip = findViewById(R.id.tvSkip)

        onboardingItems = listOf(
            OnboardingItem(
                imageResId = R.drawable.onboard_1,
                titlePrefix = "Life is short and the\nworld is",
                highlightedWord = "wide",
                description = "At Friends tours and travel, we customize reliable and trustworthy educational tours to destinations all over the world",
                buttonText = "Get Started"
            ),
            OnboardingItem(
                imageResId = R.drawable.onboard_2,
                titlePrefix = "It’s a big world out\nthere go",
                highlightedWord = "explore",
                description = "To get the best of your adventure you just need to leave and go where you like. we are waiting for you",
                buttonText = "Next"
            ),
            OnboardingItem(
                imageResId = R.drawable.onboard_3,
                titlePrefix = "People don’t take trips,\ntrips take",
                highlightedWord = "people",
                description = "To get the best of your adventure you just need to leave and go where you like. we are waiting for you",
                buttonText = "Next"
            )
        )

        viewPager.adapter = OnboardingAdapter(onboardingItems)
        setupIndicators()
        setCurrentIndicator(0)

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                setCurrentIndicator(position)
                btnAction.text = onboardingItems[position].buttonText
            }
        })

        btnAction.setOnClickListener {
            if (viewPager.currentItem + 1 < onboardingItems.size) {
                viewPager.currentItem += 1
            } else {
                navigateToSignIn()
            }
        }

        tvSkip.setOnClickListener {
            navigateToSignIn()
        }
    }

    private fun setupIndicators() {
        val indicators = arrayOfNulls<ImageView>(onboardingItems.size)
        val layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        layoutParams.setMargins(6, 0, 6, 0)

        for (i in indicators.indices) {
            indicators[i] = ImageView(applicationContext)
            indicators[i]?.setImageDrawable(
                ContextCompat.getDrawable(applicationContext, R.drawable.indicator_inactive)
            )
            indicators[i]?.layoutParams = layoutParams
            indicatorsContainer.addView(indicators[i])
        }
    }

    private fun setCurrentIndicator(index: Int) {
        val childCount = indicatorsContainer.childCount
        for (i in 0 until childCount) {
            val imageView = indicatorsContainer.getChildAt(i) as ImageView
            val drawableId = if (i == index) R.drawable.indicator_active else R.drawable.indicator_inactive
            imageView.setImageDrawable(ContextCompat.getDrawable(applicationContext, drawableId))
        }
    }

    private fun navigateToSignIn() {
        startActivity(Intent(this, SignInActivity::class.java))
        finish()
    }
}