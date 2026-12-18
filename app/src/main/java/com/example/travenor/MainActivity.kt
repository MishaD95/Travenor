package com.example.travenor

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.example.travenor.activities.SearchActivity

class MainActivity : AppCompatActivity() {

    private lateinit var navController: NavController

    private lateinit var ivNavHome: ImageView
    private lateinit var tvNavHome: TextView

    private lateinit var ivNavDetails: ImageView
    private lateinit var tvNavDetails: TextView

    private lateinit var ivNavMessages: ImageView
    private lateinit var tvNavMessages: TextView

    private lateinit var ivNavProfile: ImageView
    private lateinit var tvNavProfile: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        ivNavHome = findViewById(R.id.ivNavHome)
        tvNavHome = findViewById(R.id.tvNavHome)
        ivNavDetails = findViewById(R.id.ivNavDetails)
        tvNavDetails = findViewById(R.id.tvNavDetails)
        ivNavMessages = findViewById(R.id.ivNavMessages)
        tvNavMessages = findViewById(R.id.tvNavMessages)
        ivNavProfile = findViewById(R.id.ivNavProfile)
        tvNavProfile = findViewById(R.id.tvNavProfile)

        // 1. Home
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            navigateSafely(R.id.homeFragment)
            updateBottomBarColors(R.id.navHome)
        }

        // 2. Calendar -> DetailsFragment
        findViewById<LinearLayout>(R.id.navDetails).setOnClickListener {
            navigateSafely(R.id.detailsFragment)
            updateBottomBarColors(R.id.navDetails)
        }

        // 3. Центральна кнопка пошуку -> SearchActivity (ЛР №5)
        findViewById<ImageView>(R.id.btnNavSearch).setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }

        // 4. Messages -> MessagesFragment
        findViewById<LinearLayout>(R.id.navMessages).setOnClickListener {
            navigateSafely(R.id.messagesFragment)
            updateBottomBarColors(R.id.navMessages)
        }

        // 5. Profile -> екран реєстрації (SignUpActivity)
        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
    }

    private fun navigateSafely(destinationId: Int) {
        if (navController.currentDestination?.id != destinationId) {
            navController.navigate(destinationId)
        }
    }

    private fun updateBottomBarColors(activeId: Int) {
        val activeColor = Color.parseColor("#24BAEC")
        val inactiveColor = Color.parseColor("#7D848D")

        ivNavHome.setColorFilter(if (activeId == R.id.navHome) activeColor else inactiveColor)
        tvNavHome.setTextColor(if (activeId == R.id.navHome) activeColor else inactiveColor)

        ivNavDetails.setColorFilter(if (activeId == R.id.navDetails) activeColor else inactiveColor)
        tvNavDetails.setTextColor(if (activeId == R.id.navDetails) activeColor else inactiveColor)

        ivNavMessages.setColorFilter(if (activeId == R.id.navMessages) activeColor else inactiveColor)
        tvNavMessages.setTextColor(if (activeId == R.id.navMessages) activeColor else inactiveColor)

        ivNavProfile.setColorFilter(if (activeId == R.id.navProfile) activeColor else inactiveColor)
        tvNavProfile.setTextColor(if (activeId == R.id.navProfile) activeColor else inactiveColor)
    }
}