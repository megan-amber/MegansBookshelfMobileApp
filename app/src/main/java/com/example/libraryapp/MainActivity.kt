package com.example.libraryapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.GridView
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var bookshelfAdapter: BookshelfAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainRoot = findViewById<View>(R.id.main)
        if (mainRoot != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainRoot) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }

        // Set up the GridView and Adapter connection
        val shelfGrid = findViewById<GridView>(R.id.bookshelfGridView)
        bookshelfAdapter = BookshelfAdapter(this, BookRepository.shelf)
        if (shelfGrid != null) {
            shelfGrid.adapter = bookshelfAdapter

            //Handle clicking a book spine on the shelf
            shelfGrid.setOnItemClickListener { _, _, position, _ ->
                if (position < BookRepository.shelf.size) {
                    val clickedBook = BookRepository.shelf[position]

                    val overlay = findViewById<View>(R.id.bookDetailsOverlay)
                    val detailTitle = findViewById<TextView>(R.id.detailTitle)
                    val detailAuthor = findViewById<TextView>(R.id.detailAuthor)
                    val detailGenre = findViewById<TextView>(R.id.detailGenre)

                    detailTitle?.text = clickedBook.title
                    detailAuthor?.text = getString(R.string.author_format, clickedBook.author)
                    detailGenre?.text = getString(R.string.genre_format, clickedBook.genre)
                    overlay?.visibility = View.VISIBLE
                }
            }
        }

        //Handle clicking the "X" button to hide the overlay details view
        findViewById<ImageButton>(R.id.btnCloseDetails)?.setOnClickListener {
            findViewById<View>(R.id.bookDetailsOverlay)?.visibility = View.GONE
        }

        // Setup the Bottom Navigation Item Clicks
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        if (bottomNav != null) {
            bottomNav.selectedItemId = R.id.nav_home
            bottomNav.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_home -> true
                    R.id.nav_create -> {
                        startActivity(Intent(this, CreateActivity::class.java))
                        true
                    }
                    R.id.nav_reports -> {
                        startActivity(Intent(this, ReportsActivity::class.java))
                        true
                    }
                    R.id.nav_delete -> {
                        startActivity(Intent(this, DeleteActivity::class.java))
                        true
                    }
                    else -> false
                }
            }
        }
    }

    // Refresh the bookshelf layout whenever returning to this screen
    override fun onResume() {
        super.onResume()
        if (::bookshelfAdapter.isInitialized) {
            bookshelfAdapter.notifyDataSetChanged()
        }
        findViewById<BottomNavigationView>(R.id.bottomNavigationView)?.selectedItemId = R.id.nav_home
    }
}