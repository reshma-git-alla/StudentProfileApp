package com.example.studentprofileappe

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set the layout file
        setContentView(R.layout.activity_main)

        // Link the button with XML id
        val showButton: Button = findViewById(R.id.showButton)

        // Button click event
        showButton.setOnClickListener {

            // Show toast message
            Toast.makeText(
                this,
                "Student details displayed!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}