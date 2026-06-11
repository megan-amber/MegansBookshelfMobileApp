package com.example.libraryapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DeleteActivity : AppCompatActivity() {
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var deleteSpinner: Spinner
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_delete)
        
        val root = findViewById<View>(R.id.deleteMain)
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
        //Find the Spinner and Button views
        deleteSpinner = findViewById(R.id.spinnerBooksToDelete)
        val btnDeleteBook = findViewById<Button>(R.id.btnDeleteBook)

        //Set up the click listener for the delete button
        btnDeleteBook.setOnClickListener {
            val selectedItem = deleteSpinner.selectedItem
            if (selectedItem != null) {
                val selectedBookTitle = selectedItem.toString()

                // Find the book object in our repository that matches this title and remove it
                val bookToRemove = BookRepository.shelf.find { it.title == selectedBookTitle }
                if (bookToRemove != null) {
                    BookRepository.shelf.remove(bookToRemove)

                    // Update the spinner list options immediately
                    updateSpinnerData()

                    Toast.makeText(this, "$selectedBookTitle removed from shelf", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Your bookshelf is empty!", Toast.LENGTH_SHORT).show()
            }
        }

        // Handle clicking the "Back To Library" button
        findViewById<Button>(R.id.btnBackFromDelete)?.setOnClickListener {
            finish()
        }
    }

    // Load and refresh data inside onResume so it updates even if books change elsewhere
    override fun onResume() {
        super.onResume()
        updateSpinnerData()
    }

    // Helper function to extract book titles and feed them to the Spinner layout
    private fun updateSpinnerData() {
        val bookTitles = BookRepository.shelf.map { it.title }

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            bookTitles
        )
        
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        deleteSpinner.adapter = adapter
        deleteSpinner.isEnabled = bookTitles.isNotEmpty()
    }
}
