package com.example.libraryapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class CreateActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_create)
        
        val root = findViewById<View>(R.id.createMain)
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
                )
                insets
            }
        }
        
        // Find the XML inputs and button by their IDs
        val editBookTitle = findViewById<EditText>(R.id.editBookTitle)
        val editBookAuthor = findViewById<EditText>(R.id.editBookAuthor)
        val editBookGenre = findViewById<EditText>(R.id.editBookGenre)
        val btnSaveBook = findViewById<Button>(R.id.btnSaveBook)
        
        // Ensure the EditTexts are focusable and clickable
        editBookTitle?.apply {
            isFocusableInTouchMode = true
            isClickable = true
        }
        editBookAuthor?.apply {
            isFocusableInTouchMode = true
            isClickable = true
        }
        editBookGenre?.apply {
            isFocusableInTouchMode = true
            isClickable = true
        }

        //Set up the click listener for the "Add to Shelf" button
        btnSaveBook.setOnClickListener {
            val title = editBookTitle.text.toString().trim()
            val author = editBookAuthor.text.toString().trim()
            val genre = editBookGenre.text.toString().trim()

            // Validation: Check if the user actually typed a title
            if (title.isNotEmpty()) {
                // If no author is provided, give it a default fallback string
                val finalAuthor = if (author.isEmpty()) "Unknown Author" else author
                val finalGenre = if (genre.isEmpty()) "General" else genre

                // Create a new Book instance and add it to our global repository object
                val newBook = Book(title, finalAuthor, finalGenre)
                BookRepository.shelf.add(newBook)

                // Show a quick confirmation pop-up
                Toast.makeText(this, "$title added!", Toast.LENGTH_SHORT).show()

                // 4. Close this activity and return to the Bookshelf
                finish()
            } else {
                // Alert the user if they left the title blank
                editBookTitle.error = "Title is required"
            }
        }

        // Handle clicking the "Back To Library" button
        findViewById<Button>(R.id.btnBackFromCreate)?.setOnClickListener {
            finish()
        }
    }
}