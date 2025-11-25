package com.example.hastenote

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.util.Patterns
import android.view.View
import android.widget.*
import com.google.firebase.auth.FirebaseAuth


class Login : AppCompatActivity() {
    var emailEditText: EditText? = null
    var passwordEditText: EditText? = null
    var loginBtn: Button? = null
    var progressBar: ProgressBar? = null
    var createAccountBtnTextView: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(com.example.hastenote.R.layout.activity_login)

        emailEditText = findViewById<EditText?>(R.id.email_edit_text)
        passwordEditText = findViewById<EditText?>(R.id.password_edit_text)
        loginBtn = findViewById<Button?>(R.id.login_btn)
        progressBar = findViewById<ProgressBar?>(R.id.progress_bar)
        createAccountBtnTextView = findViewById<TextView?>(R.id.create_account_text_view_btn)

        loginBtn?.setOnClickListener { loginUser() }
        createAccountBtnTextView?.setOnClickListener {
            startActivity(Intent(this, RegisterAccount::class.java))
        }
    }

    private fun loginUser() {
        val email = emailEditText?.text.toString()
        val password = passwordEditText?.text.toString()

        val isValidated = validateData(email, password)
        if (!isValidated) return

        loginAccountInFirebase(email, password)
    }

    private fun loginAccountInFirebase(email: String, password: String) {
        val firebaseAuth = FirebaseAuth.getInstance()
        changeInProgress(true)

        firebaseAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                changeInProgress(false)
                if (task.isSuccessful) {
                    val user = firebaseAuth.currentUser
                    if (user != null && user.isEmailVerified) {
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this, "Email not verified. Please verify your email.", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, task.exception?.localizedMessage ?: "Login failed", Toast.LENGTH_SHORT).show()
                }
            }
    }

    private fun changeInProgress(inProgress: Boolean) {
        if (inProgress) {
            progressBar?.visibility = View.VISIBLE
            loginBtn?.visibility = View.GONE
        } else {
            progressBar?.visibility = View.GONE
            loginBtn?.visibility = View.VISIBLE
        }
    }

    private fun validateData(email: String, password: String): Boolean {
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEditText?.error = "Email is invalid"
            return false
        }
        if (password.length < 6) {
            passwordEditText?.error = "Password length is invalid"
            return false
        }
        return true
    }
}