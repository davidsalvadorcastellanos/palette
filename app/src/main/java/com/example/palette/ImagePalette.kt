package com.example.palette

import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.Window
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.palette.graphics.Palette

class ImagePalette : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        window.requestFeature(Window.FEATURE_CONTENT_TRANSITIONS)

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image_palette)

        // Transicion compartida
        window.sharedElementEnterTransition = android.transition.ChangeBounds().apply {
            duration = 1000
        }

        // Animacion entrada
        val fade = android.transition.Fade().apply {
            duration = 1000
        }

        // Animacion entrada aplicada
        window.enterTransition = fade

        // Animacion salida
        val slide = android.transition.Slide().apply {
            duration = 800
            slideEdge = android.view.Gravity.END
        }
        window.exitTransition = slide

        // Variables
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        val imageView: ImageView = findViewById(R.id.imageView)
        val tvLightVibrant: TextView = findViewById(R.id.tvLightVibrant)
        val tvMuted: TextView = findViewById(R.id.tvMuted)
        val tvDarkMuted: TextView = findViewById(R.id.tvDarkMuted)
        val tvLightMuted: TextView = findViewById(R.id.tvLightMuted)
        val back: CoordinatorLayout = findViewById(R.id.back)


        setSupportActionBar(toolbar)

        // Imagen seleccionada
        val selectedImage = intent.getIntExtra("image_resource", 0)
        imageView.setImageResource(selectedImage)

        // Crear Bitmap
        val bitmap = BitmapFactory.decodeResource(resources, selectedImage)

        // Generar paleta de colores
        Palette.from(bitmap).generate { palette ->
            if (palette != null) {
                // Colores obtenidos (con valores por defecto)
                val vibrant = palette.getVibrantColor(0xFF000000.toInt())
                val darkVibrant = palette.getDarkVibrantColor(0xFF000000.toInt())
                val lightVibrant = palette.getLightVibrantColor(0xFFFFFFFF.toInt())
                val muted = palette.getMutedColor(0xFF888888.toInt())
                val darkMuted = palette.getDarkMutedColor(0xFF444444.toInt())
                val lightMuted = palette.getLightMutedColor(0xFFCCCCCC.toInt())


                // Aplicar colores
                toolbar.setBackgroundColor(vibrant)

                window.statusBarColor = darkVibrant
                tvLightVibrant.setBackgroundColor(lightVibrant)
                tvMuted.setBackgroundColor(muted)
                tvDarkMuted.setBackgroundColor(darkMuted)
                tvLightMuted.setBackgroundColor(lightMuted)
                back.setBackgroundColor(darkVibrant)
            }
        }
    }
}
