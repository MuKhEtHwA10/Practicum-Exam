package com.example.practicumexam

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailedScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnDisplay = findViewById<Button>(R.id.btnDisplay)
        val btnNavigation = findViewById<Button>(R.id.btnNavigation)
        val txtOutput = findViewById<TextView>(R.id.txtOutput)

        btnDisplay.setOnClickListener {
            if (MainActivity.itemArray.isEmpty()) {
                txtOutput.text = "No gear added yet"
                Log.d("INVENTORY APP", "No gear added yet")
            } else {
                var output = ""
                for (i in MainActivity.itemArray.indices) {
                    output += """
                    Item: ${MainActivity.itemArray[i]}
                    Category: ${MainActivity.categoryArray[i]}
                    Quantity: ${MainActivity.quantityArray[i]}
                    Comments: ${MainActivity.commentsArray[i]}
                """.trimIndent()
                    output += "\n\n"
                }
                txtOutput.text = output
                Log.d("INVENTORY APP", "Displayed full gear list")
            }
        }

        btnNavigation.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
