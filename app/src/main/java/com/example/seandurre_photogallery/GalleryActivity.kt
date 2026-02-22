package com.example.seandurre_photogallery

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.GridView
import androidx.appcompat.app.AppCompatActivity
//Sean Durre
//PA 4.4
//2/21/2022
class GalleryActivity : AppCompatActivity() {

    private lateinit var imgGrid: GridView
    private lateinit var imagesList: List<GridViewModal>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        // Title + icon in action bar
        supportActionBar?.title = getString(R.string.app_name)
        supportActionBar?.setIcon(R.mipmap.ic_launcher_foreground)
        supportActionBar?.setDisplayUseLogoEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        imgGrid = findViewById(R.id.imagesGrid)

        // 6 images (drawables must exist in res/drawable)
        imagesList = listOf(
            GridViewModal("Dogs", R.drawable.img_dogs, R.string.dogs_img),
            GridViewModal("Elias", R.drawable.img_e, R.string.elias_img),
            GridViewModal("Elias (King)", R.drawable.img_e_king, R.string.elias_king_img),
            GridViewModal("Elias & Taven", R.drawable.img_e_t, R.string.elias_taven_img),
            GridViewModal("Taven", R.drawable.img_t, R.string.taven_img),
            GridViewModal("Wife & Taven", R.drawable.img_w_t, R.string.wife_taven_img)
        )

        val imgAdapter = ImageAdapter(this@GalleryActivity, imagesList)
        imgGrid.adapter = imgAdapter

        imgGrid.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, ImageDetailActivity::class.java)
            intent.putExtra("imageId", imagesList[position].imageId)
            intent.putExtra("title", imagesList[position].imageName)
            intent.putExtra("contentDescResId", imagesList[position].contentDescResId)
            startActivity(intent)
        }
    }
}