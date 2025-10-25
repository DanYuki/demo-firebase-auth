package com.example.firebaseauthentication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class LoginActivity : AppCompatActivity() {
    private lateinit var auth : FirebaseAuth
    private lateinit var edit_email : EditText
    private lateinit var  edit_password : EditText
    private lateinit var btn_login : Button
    private lateinit var tv_register : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inisialisasi satu-satu per komponen view yang sudah di-define sebagai props class
        auth = Firebase.auth
        edit_email = findViewById(R.id.edit_login_email)
        edit_password = findViewById(R.id.edit_login_password)
        btn_login = findViewById(R.id.btn_register)
        tv_register = findViewById(R.id.tv_register)

        // Kasih onClickListener ke btn_login
        btn_login.setOnClickListener {
            login()
        }

        // Kasih onClickListener ke tv_register
        tv_register.setOnClickListener {
            // Kasih intent yang mengarahkan ke HomeActivity, alias halaman utama
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun login() {
        val email = edit_email.text.toString()
        val password = edit_password.text.toString()

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Sign in success, update UI with the signed-in user's information
                    Log.d("LOGIN SUCCESS", "signInWithEmail:success")
                    val user = auth.currentUser

                    // Kasih intent yang mengarahkan ke HomeActivity, alias halaman utama
                    val intent = Intent(this, HomeActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    // If sign in fails, display a message to the user.
                    Log.w("LOGIN FAIL", "signInWithEmail:failure", task.exception)
                    Toast.makeText(
                        baseContext,
                        "Authentication failed.",
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            }
    }
}