package com.example.libraryapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class BookshelfAdapter(private val context: Context, private val dataSource: ArrayList<Book>) : BaseAdapter() {

    private val inflater: LayoutInflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    // Tells the GridView how many books to draw
    override fun getCount(): Int = dataSource.size

    // Gets the data item for a specific position in the grid
    override fun getItem(position: Int): Any = dataSource[position]

    // Required method, we can just return the position index
    override fun getItemId(position: Int): Long = position.toLong()

    // This handles inflating the item_book.xml layout and setting up the text and rotation
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val rowView = convertView ?: inflater.inflate(R.layout.item_book, parent, false)

        // Find the TextView inside item_book.xml
        val bookTitleTextView = rowView.findViewById<TextView>(R.id.bookSpineTitle)

        // Get the specific book for this grid cell slot
        val currentBook = getItem(position) as Book

        // Update the spine text with the actual book title
        bookTitleTextView.text = currentBook.title

        return rowView
    }
}