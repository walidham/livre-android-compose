package com.livre.chapitre1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvCounter = findViewById< TextView>(R.id.tvCounter)
        val btnIncrement = findViewById< Button>(R.id.btnIncrement)
        val etInput = findViewById< EditText>(R.id.etInput)

        // Incrémenter -> mettre à jour explicitement le TextView
        btnIncrement.setOnClickListener {
            counter++
            tvCounter.text = counter.toString()
        }

        // Exemple de lecture/écriture impérative :
        // quand on perd le focus, on copie le texte de l'EditText dans le TextView
        etInput.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                tvCounter.text = etInput.text.toString()
                Toast.makeText(this,"Focu", Toast.LENGTH_LONG).show()
            }
        }
    }
}