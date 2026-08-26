package com.world.donations_app_with_calc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class Registers : AppCompatActivity() {
    //declare your controls
    private lateinit var edEmail: EditText
    private lateinit var edPassword: EditText
    private lateinit var btnRegister: Button

    //instance of authentication
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registers)

        //new code linking controlls
        edEmail = findViewById(R.id.emailEditText)
        edPassword = findViewById(R.id.passwordEditText)
        btnRegister = findViewById(R.id.registerButton)
        auth = FirebaseAuth.getInstance()
        btnRegister.setOnClickListener {
            val email = edEmail.text.toString()
            val password = edPassword.text.toString()
            if (email.isNotEmpty() && password.isNotEmpty()) {
                auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        //registration successful
                        Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, Logins::class.java))
                        finish()
                    } else {
                        //registration failed
                        Toast.makeText(this, "Registration Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.registerLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}