package com.example.biblio1

import android.graphics.Color
import android.os.Bundle
import android.util.Patterns
import android.view.WindowManager
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.example.biblio1.AdapterLivres
import com.example.biblio1.Livre
import com.example.biblio1.R


class MainActivity : AppCompatActivity() {

    private lateinit var etTitre: EditText
    private lateinit var etPrix: EditText
    private lateinit var etImageUrl: EditText
    private lateinit var btnAjouter: Button
    private lateinit var btnReset: Button
    private lateinit var rbDarkMode: RadioButton
    private lateinit var rvLivres: RecyclerView
    private lateinit var adapter: AdapterLivres
    private lateinit var livres: MutableList<Livre>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Views
        etTitre = findViewById(R.id.etTitre)
        etPrix = findViewById(R.id.etPrix)
        etImageUrl = findViewById(R.id.etImageUrl)
        btnAjouter = findViewById(R.id.btnAjouter)
        btnReset = findViewById(R.id.btnReset)
        rbDarkMode = findViewById(R.id.rbDarkMode)
        rvLivres = findViewById(R.id.rvLivres)

        // Données initiales (exemples)
        livres = mutableListOf(
            Livre("L'Étranger", 120.0, "https://images.unsplash.com/photo-1512820790803-83ca734da794", true),
            Livre("1984", 150.0, "https://images.unsplash.com/photo-1524995997946-a1c2e315a42f", false),
            Livre("Le Petit Prince", 100.0, "https://images.unsplash.com/photo-1529651737248-dad5eeb55b02", true)

        )

        adapter = AdapterLivres(livres)
        rvLivres.layoutManager = LinearLayoutManager(this)
        rvLivres.adapter = adapter

        // Bouton ajouter : validation
        btnAjouter.setOnClickListener {
            val titre = etTitre.text.toString().trim()
            val prixText = etPrix.text.toString().trim()
            val imageUrl = etImageUrl.text.toString().trim()

            // Vérifications
            if (titre.isEmpty()) {
                etTitre.error = "Le titre ne doit pas être vide"
                etTitre.requestFocus()
                return@setOnClickListener
            }

            if (prixText.isEmpty()) {
                etPrix.error = "Le prix ne doit pas être vide"
                etPrix.requestFocus()
                return@setOnClickListener
            }

            val prix = try {
                prixText.toDouble()
            } catch (e: NumberFormatException) {
                etPrix.error = "Prix invalide"
                etPrix.requestFocus()
                return@setOnClickListener
            }

            if (prix <= 0.0) {
                etPrix.error = "Le prix doit être supérieur à 0"
                etPrix.requestFocus()
                return@setOnClickListener
            }

            if (imageUrl.isEmpty()) {
                etImageUrl.error = "L'URL de l'image ne doit pas être vide"
                etImageUrl.requestFocus()
                return@setOnClickListener
            }

            // Vérifier si imageUrl est une URL valide
            if (!Patterns.WEB_URL.matcher(imageUrl).matches()) {
                etImageUrl.error = "URL invalide"
                etImageUrl.requestFocus()
                return@setOnClickListener
            }

            // Si tout est OK : créer le livre et l'ajouter
            val nouveauLivre = Livre(titre, prix, imageUrl, disponible = true)
            adapter.addLivre(nouveauLivre)
            // Scroll vers le haut pour voir le nouvel élément
            rvLivres.scrollToPosition(0)

            // Vider les champs
            etTitre.text.clear()
            etPrix.text.clear()
            etImageUrl.text.clear()

            Toast.makeText(this, "Livre ajouté", Toast.LENGTH_SHORT).show()
        }

        // Reset (remet la liste initiale)
        btnReset.setOnClickListener {
            adapter.resetList(listOf(
                Livre("L'Étranger", 120.0, "https://example.com/cover1.jpg", true),
                Livre("1984", 150.0, "https://example.com/cover2.jpg", false),
                Livre("Le Petit Prince", 100.0, "https://example.com/cover3.jpg", true)
            ))
            Toast.makeText(this, "Liste réinitialisée", Toast.LENGTH_SHORT).show()
        }

        // Mode sombre (démonstration simple : change couleur de fond)
        rbDarkMode.setOnCheckedChangeListener { _, isChecked ->
            val root = findViewById<LinearLayout>(R.id.rootLayout)
            if (isChecked) {
                root.setBackgroundColor(Color.parseColor("#121212"))
                window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            } else {
                root.setBackgroundColor(Color.WHITE)
            }
        }
    }
}
