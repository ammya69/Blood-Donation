package com.example.blooddonation

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import com.example.blooddonation.models.Donor

object FirebaseHelper {
    val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val db: DatabaseReference = FirebaseDatabase.getInstance().getReference("donors")

    fun registerUser(email: String, password: String, onResult: (Boolean, String?) -> Unit) {
        if (email.isEmpty() || password.isEmpty()) {
            onResult(false, "Email and password cannot be empty")
            return
        }
        if (password.length < 6) {
            onResult(false, "Password must be at least 6 characters")
            return
        }
        
        auth.createUserWithEmailAndPassword(email.trim(), password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true, null)
                } else {
                    val error = when (task.exception?.message) {
                        "The email address is already in use by another account." -> "Email already registered"
                        "The email address is badly formatted." -> "Invalid email format"
                        "The given password is invalid." -> "Password too weak"
                        else -> task.exception?.message ?: "Registration failed"
                    }
                    onResult(false, error)
                }
            }
    }

    fun loginUser(email: String, password: String, onResult: (Boolean, String?) -> Unit) {
        if (email.isEmpty() || password.isEmpty()) {
            onResult(false, "Email and password cannot be empty")
            return
        }
        
        auth.signInWithEmailAndPassword(email.trim(), password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true, null)
                } else {
                    val error = when {
                        task.exception?.message?.contains("password is invalid") == true -> "Invalid password"
                        task.exception?.message?.contains("no user record") == true -> "Email not registered"
                        task.exception?.message?.contains("network error") == true -> "Network connection error"
                        task.exception?.message?.contains("too many requests") == true -> "Too many failed attempts. Try again later"
                        else -> task.exception?.message ?: "Login failed"
                    }
                    onResult(false, error)
                }
            }
    }

    fun addDonor(donor: Donor, onResult: (Boolean, String?) -> Unit) {
        db.child(donor.uid).setValue(donor)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true, null)
                } else {
                    onResult(false, task.exception?.message)
                }
            }
    }

    fun getDonors(onResult: (List<Donor>) -> Unit) {
        db.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val donors = snapshot.children.mapNotNull { it.getValue(Donor::class.java) }
                onResult(donors)
            }
            override fun onCancelled(error: DatabaseError) { onResult(emptyList()) }
        })
    }

    fun getDonorByUid(uid: String, onResult: (Donor?) -> Unit) {
        db.child(uid).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val donor = snapshot.getValue(Donor::class.java)
                onResult(donor)
            }
            override fun onCancelled(error: DatabaseError) {
                onResult(null)
            }
        })
    }
} 