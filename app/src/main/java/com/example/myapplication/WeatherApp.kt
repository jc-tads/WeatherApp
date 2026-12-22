package com.example.myapplication

import android.app.Application
import android.content.Intent
import com.google.firebase.auth.FirebaseAuth

class WeatherApp : Application() {

    private lateinit var auth: FirebaseAuth

    private val FLAGS =
        Intent.FLAG_ACTIVITY_SINGLE_TOP or
                Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_CLEAR_TASK

    override fun onCreate() {
        super.onCreate()

        auth = FirebaseAuth.getInstance()

        auth.addAuthStateListener { firebaseAuth ->
            val destination = if (firebaseAuth.currentUser != null) {
                MainActivity::class.java
            } else {
                LoginActivity::class.java
            }

            val intent = Intent(this, destination).apply {
                flags = FLAGS
            }

            startActivity(intent)
        }
    }
}