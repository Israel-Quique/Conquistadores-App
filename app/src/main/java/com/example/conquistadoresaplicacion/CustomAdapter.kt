package com.example.conquistadoresaplicacion

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class CustomAdapter(context: Context, items: List<ListItem>) : ArrayAdapter<ListItem>(context, 0, items) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var itemView = convertView
        if (itemView == null) {
            itemView = LayoutInflater.from(context).inflate(R.layout.list_item_layout, parent, false)
        }

        val currentItem = getItem(position)

        val textView = itemView!!.findViewById<TextView>(R.id.textView)
        val imageView = itemView.findViewById<ImageView>(R.id.imageView)

        textView.text = currentItem?.texto
        imageView.setImageResource(currentItem?.imagenResId ?: R.drawable.conquistadoresicono)

        return itemView
    }
}