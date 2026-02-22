package com.example.seandurre_photogallery

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ImageDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image_detail)

        supportActionBar?.setIcon(R.mipmap.ic_launcher_foreground)
        supportActionBar?.setDisplayUseLogoEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val imgLarge = findViewById<ImageView>(R.id.imgLarge)
        val txtLargeTitle = findViewById<TextView>(R.id.txtLargeTitle)

        val imageId = intent.getIntExtra("imageId", 0)
        val title = intent.getStringExtra("title") ?: "Selected Image"
        val contentDescResId = intent.getIntExtra("contentDescResId", 0)

        supportActionBar?.title = title
        txtLargeTitle.text = title

        if (imageId != 0) {
            imgLarge.setImageResource(imageId)
        }
        if (contentDescResId != 0) {
            imgLarge.contentDescription = getString(contentDescResId)
        }
    }
}