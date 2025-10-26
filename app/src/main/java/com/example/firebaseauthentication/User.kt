package com.example.firebaseauthentication

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class User(val nama: String? = null, val posisi: String? = null) {
    // Null default values create a no-argument default constructor, which is needed
    // for deserialization from a DataSnapshot.
}