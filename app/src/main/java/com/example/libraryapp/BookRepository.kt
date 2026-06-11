package com.example.libraryapp

// Create a new file: Book.kt
data class Book(val title: String, val author: String, val genre: String)

// Update your BookRepository.kt
object BookRepository {
    val shelf = ArrayList<Book>().apply {
        add(Book("The Great Gatsby", "F. Scott Fitzgerald", "Classic"))
        add(Book("1984", "George Orwell", "Dystopian"))
        add(Book("The Hobbit", "J.R.R. Tolkien", "Fantasy"))
    }
}