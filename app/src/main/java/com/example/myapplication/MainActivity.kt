package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity"
    private lateinit var nom: EditText
    private lateinit var email: EditText
    private lateinit var phone: EditText
    private lateinit var adresse: EditText
    private lateinit var ville: EditText
    private lateinit var btnEnvoyer: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nom = findViewById(R.id.nom)
        email = findViewById(R.id.email)
        phone = findViewById(R.id.phone)
        adresse = findViewById(R.id.adresse)
        ville = findViewById(R.id.ville)
        btnEnvoyer = findViewById(R.id.btnEnvoyer)

        btnEnvoyer.setOnClickListener {
            Log.d(TAG, "Envoyer button clicked")
            val sNom = nom.text.toString().trim()
            val sEmail = email.text.toString().trim()
            val sPhone = phone.text.toString().trim()
            val sAdresse = adresse.text.toString().trim()
            val sVille = ville.text.toString().trim()
            Log.d(TAG, "Nom: $sNom, Email: $sEmail")

            if (sNom.isEmpty() || sEmail.isEmpty()) {
                Log.d(TAG, "Validation failed: Nom or Email is empty")
                Toast.makeText(this, "Nom et Email sont obligatoires.", Toast.LENGTH_SHORT).show()
            } else {
                Log.d(TAG, "Validation passed. Starting Screen2Activity")
                val i = Intent(this@MainActivity, Screen2Activity::class.java)
                i.putExtra("nom", sNom)
                i.putExtra("email", sEmail)
                i.putExtra("phone", sPhone)
                i.putExtra("adresse", sAdresse)
                i.putExtra("ville", sVille)
                startActivity(i)
            }
        }
    }
}