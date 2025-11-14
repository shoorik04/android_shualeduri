package com.example.shualeduri

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import android.graphics.Paint
import android.widget.TextView
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)   // uses activity_main.xml

        val startButton = findViewById<Button>(R.id.button)

        startButton.setOnClickListener {
            // Go to the catalog screen
            val intent = Intent(this@MainActivity, catalog::class.java)
            // If your class is named CatalogActivity instead, use that:
            // val intent = Intent(this@MainActivity, CatalogActivity::class.java)
            startActivity(intent)
        }
    }

}