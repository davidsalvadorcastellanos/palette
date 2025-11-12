package com.example.palette

import android.app.Activity
import android.app.ActivityOptions
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class CardsAdapter(private val items: ArrayList<Tarjeta>) :
    RecyclerView.Adapter<CardsAdapter.TarjViewHolder>() {

    private var onClickListener: View.OnClickListener? = null

    fun setOnClick(listener: View.OnClickListener) {
        onClickListener = listener
    }

    class TarjViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagen: ImageView = itemView.findViewById(R.id.image1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TarjViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cards, parent, false)
        return TarjViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: TarjViewHolder, position: Int) {
        val item = items[position]
        val context: Context = holder.itemView.context

        //Asigna la imagen al ImageView del item
        holder.imagen.setImageResource(item.imagen)

        //Cuando el usuario toca la tarjeta
        holder.itemView.setOnClickListener {
            val intent = Intent(context, ImagePalette::class.java)
            intent.putExtra("image_resource", item.imagen)

            //Asegurate de que el contexto es una Activity
            val activity = context as? Activity

            if (activity != null) {
                //Crear la animacion compartida entre Activities
                val options = ActivityOptions.makeSceneTransitionAnimation(
                    activity,
                    holder.imagen,
                    "tranphoto"
                )

                activity.startActivity(intent, options.toBundle())
            } else {
                context.startActivity(intent)
            }
        }
    }

    override fun getItemCount(): Int = items.size
}
