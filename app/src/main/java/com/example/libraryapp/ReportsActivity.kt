package com.example.libraryapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ReportsActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reports)
        
        val root = findViewById<View>(R.id.reportsMain)
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }

        // Handle clicking the "Back To Library" button
        findViewById<android.widget.Button>(R.id.btnBackToMain)?.setOnClickListener {
            finish()
        }
    }
    override fun onResume() {
        super.onResume()

        // Find the metric text label from activity_reports.xml
        val textTotalBooks = findViewById<TextView>(R.id.textTotalBooks)

        // Safely extract the total count from the repository
        val totalBooksCount = BookRepository.shelf.size

        // Combine the resource string with the dynamic number count
        // "Total Books Read: 0" becomes "Total Books Read: X"
        textTotalBooks.text = getString(R.string.label_total_books).replace("0", totalBooksCount.toString())

        // Find and update Favorite Genre
        val textFavoriteGenre = findViewById<TextView>(R.id.textFavoriteGenre)
        val faveGenre = BookRepository.shelf
            .groupBy { it.genre }
            .maxByOrNull { it.value.size }?.key ?: "N/A"
        
        textFavoriteGenre?.text = getString(R.string.label_fave_genre).replace("N/A", faveGenre)
    }
}