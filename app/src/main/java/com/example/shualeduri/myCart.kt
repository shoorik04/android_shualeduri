package com.example.shualeduri

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class myCart : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_my_cart)

        val btnPlus = findViewById<TextView>(R.id.btnPlus)
        val btnMinus = findViewById<TextView>(R.id.btnMinus)
        val tvQuantity = findViewById<TextView>(R.id.tvQuantity)
        val tvTotalAmount = findViewById<TextView>(R.id.tvTotalAmount)
        val tvSubtotal = findViewById<TextView>(R.id.tvSubtotal)
        val btnPlaceOrder = findViewById<Button>(R.id.btnPlaceOrder)

        val pricePerItem = 120
        var quantity = tvQuantity.text.toString().toIntOrNull() ?: 1

        fun updateTotals() {
            tvQuantity.text = quantity.toString()
            val total = pricePerItem * quantity
            tvTotalAmount.text = "$total $"
            tvSubtotal.text = "Subtotal ($quantity items)"
        }

        updateTotals()

        btnPlus.setOnClickListener {
            quantity += 1
            updateTotals()
        }

        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity -= 1
                updateTotals()
            }
        }

        // 👉 Go to success screen when "Place Order" is clicked
        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this@myCart, success::class.java)
            startActivity(intent)
        }
    }
}
