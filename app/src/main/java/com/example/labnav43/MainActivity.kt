package com.example.labnav43

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private val viewModel: NavViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel.destination.observe(this) { navId ->
            showPage(navId)
        }
    }

    private fun showPage(navId: Int) {
        // Jika halaman yang sama sudah tampil (misalnya setelah rotasi), abaikan
        val current = supportFragmentManager.findFragmentById(R.id.pageContainer)
        if (current?.arguments?.getInt("NAV_ID") == navId) return

        val title = when (navId) {
            R.id.nav_profile -> "Profile"
            R.id.nav_settings -> "Settings"
            R.id.nav_about -> "About"
            else -> "Home"
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.pageContainer, PageFragment.newInstance(title, navId))
            .commit()
    }
}