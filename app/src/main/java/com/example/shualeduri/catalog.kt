package com.example.shualeduri

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class catalog : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_catalog)  // this layout you just sent

        val addToCart = findViewById<TextView>(R.id.textView9)

        addToCart.setOnClickListener {
            // Go to MyCart screen
            val intent = Intent(this@catalog, myCart::class.java)
            // If your class is named MyCartActivity instead, use that name:
            // val intent = Intent(this@catalog, MyCartActivity::class.java)
            startActivity(intent)
        }

    }
}