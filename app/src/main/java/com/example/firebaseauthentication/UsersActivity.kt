package com.example.firebaseauthentication

import android.app.AlertDialog
import android.content.DialogInterface
import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.Firebase
import com.google.firebase.database.FirebaseDatabase

class UsersActivity : AppCompatActivity() {
    private lateinit var database: FirebaseDatabase
    private lateinit var recycler_users: RecyclerView
    private lateinit var fab_tambahUser: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_users)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        // Inisialisasi Komponen dari layout
        recycler_users = findViewById(R.id.recycler_users)
        fab_tambahUser = findViewById(R.id.fab_tambahUser)

        // Setup/Inisialisasi database firebase
        database =
            FirebaseDatabase.getInstance("https://fir-authentication-5cefd-default-rtdb.asia-southeast1.firebasedatabase.app/")

        fab_tambahUser.setOnClickListener {
            val dialogBuilder = AlertDialog.Builder(this)
            val dialogView = layoutInflater.inflate(R.layout.input_user, null)
            dialogBuilder.setView(dialogView)
                .setTitle("Tambahkan User Baru")
                .setNegativeButton("Batal") { dialog, _ ->
                    dialog.dismiss()
                }
                .setPositiveButton("Submit") { dialog, _ ->
                    val nama = dialogView.findViewById<EditText>(R.id.et_nama).text.toString()
                    val posisi = dialogView.findViewById<EditText>(R.id.et_posisi).text.toString()
                    tambahUser(nama, posisi)
                }
                .create()
                .show()
        }
    }

    private fun tambahUser(nama: String, posisi: String) {
        // Kasih logic untuk input ke database
        val userBaru = User(nama, posisi)
        val userRef = database.getReference("users")
        userRef.push().setValue(userBaru)
    }
}