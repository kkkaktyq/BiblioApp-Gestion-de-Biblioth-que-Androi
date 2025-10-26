package com.example.biblio1

import android.app.AlertDialog
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.biblio1.Livre
import com.example.biblio1.R
import com.example.biblio1.AdapterLivres

class AdapterLivres(
    private val livres: MutableList<Livre>
) : RecyclerView.Adapter<AdapterLivres.LivreViewHolder>() {

    inner class LivreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivCover: ImageView = itemView.findViewById(R.id.iCover)
        val tvTitre: TextView = itemView.findViewById(R.id.tTitre)
        val tvPrix: TextView = itemView.findViewById(R.id.tPrix)
        val tvDisponible: TextView = itemView.findViewById(R.id.tDisponible)
        val cbSelection: CheckBox = itemView.findViewById(R.id.cSelection)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LivreViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.livre_item, parent, false)
        return LivreViewHolder(view)
    }

    override fun onBindViewHolder(holder: LivreViewHolder, position: Int) {
        val livre = livres[position]

        holder.tvTitre.text = livre.titre
        holder.tvPrix.text = "${livre.prix} DH"
        holder.tvDisponible.text = if (livre.disponible) "Disponible" else "Non disponible"
        holder.tvDisponible.setTextColor(
            if (livre.disponible) Color.parseColor("#2E7D32") else Color.parseColor("#C62828")
        )
        holder.cbSelection.isChecked = livre.disponible
        holder.cbSelection.isEnabled = false

        Glide.with(holder.itemView.context)
            .load(livre.imageUrl)
            .placeholder(R.mipmap.ic_launcher)
            .error(R.mipmap.ic_launcher)
            .into(holder.ivCover)

        holder.itemView.setOnClickListener {
            val ctx = holder.itemView.context
            val builder = AlertDialog.Builder(ctx)
            builder.setTitle(livre.titre)

            val dispoText = if (livre.disponible) {
                "<font color='#2E7D32'>Disponible</font>"
            } else {
                "<font color='#C62828'>Non disponible</font>"
            }

            val message = "Prix: ${livre.prix} DH<br/>Disponibilité: $dispoText"
            builder.setMessage(android.text.Html.fromHtml(message))
            builder.setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            builder.setNeutralButton("Supprimer") { dialog, _ ->
                val position = holder.adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val removed = livres.removeAt(position)
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, livres.size)
                    Toast.makeText(ctx, "${removed.titre} supprimé", Toast.LENGTH_SHORT).show()
                }
                dialog.dismiss()
            }
            builder.show()
        }
    }

    override fun getItemCount(): Int = livres.size

    fun addLivre(livre: Livre) {
        livres.add(0, livre)
        notifyItemInserted(0)
    }

    fun resetList(newList: List<Livre>) {
        livres.clear()
        livres.addAll(newList)
        notifyDataSetChanged()
    }
}
