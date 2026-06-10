package com.example.practicumexam

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    companion object {
        val itemArray = ArrayList<String>()
        val categoryArray = ArrayList<String>()
        val quantityArray = ArrayList<Number>()
        val commentsArray = ArrayList<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtItem = findViewById<EditText>(R.id.edtItem)
        val edtCategory = findViewById<EditText>(R.id.edtCategory)
        val edtQuantity = findViewById<EditText>(R.id.edtQuantity)
        val edtComments = findViewById<EditText>(R.id.edtComments)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnNext = findViewById<Button>(R.id.btnNext)

        btnAdd.setOnClickListener {
            val item = edtItem.text.toString()
            val category = edtCategory.text.toString()
            val quantityStr = edtQuantity.text.toString()
            val comments = edtComments.text.toString()

            // Error handling
            if (item.isEmpty() || category.isEmpty() || quantityStr.isEmpty() || comments.isEmpty()) {
                Toast.makeText(this, "Please fill in the missing information", Toast.LENGTH_SHORT).show()
                Log.e("INPUT ERROR", "INSUFFICIENT INFORMATION")
                return@setOnClickListener
            }

            try {
                val quantity = quantityStr.toInt()

                itemArray.add(item)
                categoryArray.add(category)
                quantityArray.add(quantity)
                commentsArray.add(comments)

                Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show()
                Log.e("INVENTORY_APP", "Item added successfully")

                // CLEAR INPUTS
                edtItem.text.clear()
                edtCategory.text.clear()
                edtQuantity.text.clear()
                edtComments.text.clear()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Quantity must be a number", Toast.LENGTH_SHORT).show()
                Log.e("INPUT ERROR", "Invalid quantity")
            }
        }

        btnNext.setOnClickListener {
            val intent = Intent(this, DetailedScreen::class.java)
            startActivity(intent)
            finish()
        }
    }
}
