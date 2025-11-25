package com.example.hastenote

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.os.Handler
import android.os.Looper
import com.google.firebase.auth.FirebaseAuth

//import com.google.firebase.auth.FirebaseAuth
//import com.google.firebase.auth.FirebaseUser


class SplashScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_screen)

        Handler(Looper.getMainLooper()).postDelayed({
            val currentUser = FirebaseAuth.getInstance().currentUser
            if (currentUser == null) {
                startActivity(Intent(this, Login::class.java))
            } else {
                startActivity(Intent(this, MainActivity::class.java))
            }
//            startActivity(Intent(this, RegisterAccount::class.java))
            finish()
        }, 1618)
    }
}