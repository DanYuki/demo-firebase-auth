package com.example.firebaseauthentication

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class MainActivity : AppCompatActivity() {
    private lateinit var auth : FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize the auth object
        auth = Firebase.auth
    }

    override fun onStart() {
        super.onStart()

        // Inisialisasi currentUser
        val currentUser = auth.currentUser

        // Jika user ada/tidak null
        if (currentUser != null) {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)

            // Pakai finish agar user tidak bisa back ke sini
            finish()
        } else {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // Pakai finish agar user tidak bisa back ke sini
            finish()
        }
    }
}