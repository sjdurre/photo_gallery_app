package com.example.seandurre_photogallery

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

internal class ImageAdapter(
    private val context: Context,
    private val imagesList: List<GridViewModal>
) : BaseAdapter() {

    private var layoutInflater: LayoutInflater? = null

    override fun getCount(): Int = imagesList.size
    override fun getItem(position: Int): Any? = null
    override fun getItemId(position: Int): Long = 0

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var view = convertView

        if (layoutInflater == null) {
            layoutInflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        }

        if (view == null) {
            view = layoutInflater!!.inflate(R.layout.row_item, parent, false)
        }

        val imageView = view!!.findViewById<ImageView>(R.id.imgRowItem)
        val textView = view.findViewById<TextView>(R.id.txtRowItem)

        val item = imagesList[position]
        imageView.setImageResource(item.imageId)
        imageView.contentDescription = context.getString(item.contentDescResId)
        textView.text = item.imageName

        return view
    }
}