package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Screen2Activity : AppCompatActivity() {

    private lateinit var recap: TextView
    private lateinit var btnRetour: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen2)

        recap = findViewById(R.id.recap)
        btnRetour = findViewById(R.id.btnRetour)

        val intent = intent
        val nom = intent.getStringExtra("nom")
        val email = intent.getStringExtra("email")
        val phone = intent.getStringExtra("phone")
        val adresse = intent.getStringExtra("adresse")
        val ville = intent.getStringExtra("ville")

        val resume = "Nom : ${safe(nom)}\n" +
                     "Email : ${safe(email)}\n" +
                     "Phone : ${safe(phone)}\n" +
                     "Adresse : ${safe(adresse)}\n" +
                     "Ville : ${safe(ville)}"

        recap.text = resume

        btnRetour.setOnClickListener {
            finish()
        }
    }

    private fun safe(s: String?): String {
        return if (s.isNullOrBlank()) "—" else s.trim()
    }
}