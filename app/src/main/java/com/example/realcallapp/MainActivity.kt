package com.example.realcallapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private val PERMISSION_CODE = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Step 1: Ask permissions
        checkPermissions()

        // Step 2: Bottom Navigation setup
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        // Default screen → Dial
        loadFragment(DialFragment())

        bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_dial -> {
                    loadFragment(DialFragment())
                }

                R.id.nav_logs -> {
                    loadFragment(CallLogFragment())
                }

                R.id.nav_contacts -> {
                    loadFragment(ContactFragment())
                }
            }

            true
        }
    }

    // Fragment Loader Function
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }

    // Runtime Permission Handling
    private fun checkPermissions() {

        val permissions = arrayOf(
            Manifest.permission.CALL_PHONE,
            Manifest.permission.READ_CONTACTS,
            Manifest.permission.READ_CALL_LOG
        )

        val notGranted = permissions.filter {
            checkSelfPermission(it) != PackageManager.PERMISSION_GRANTED
        }

        if (notGranted.isNotEmpty()) {
            requestPermissions(notGranted.toTypedArray(), PERMISSION_CODE)
        }
    }
}