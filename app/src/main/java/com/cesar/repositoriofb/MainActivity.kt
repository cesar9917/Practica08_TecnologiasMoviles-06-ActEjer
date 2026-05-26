package com.cesar.repositoriofb

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerSeccion: Spinner
    private lateinit var spinarea: Spinner
    private lateinit var editTextText: EditText
    private lateinit var btnregistrar: Button
    private lateinit var btnmostrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerSeccion = findViewById(R.id.spinner)
        spinarea = findViewById(R.id.spinarea)
        editTextText = findViewById(R.id.editTextText)
        btnregistrar = findViewById(R.id.btnregistrar)
        btnmostrar = findViewById(R.id.btnmostrar)

        btnregistrar.setOnClickListener {
            guardarClase()
        }

        btnmostrar.setOnClickListener {
            startActivity(Intent(this, MostrarActivity::class.java))
        }
    }

    private fun guardarClase() {

        val ref = FirebaseDatabase.getInstance()
            .getReference("Clases")
            .child("Lecciones")

        val id = ref.push().key ?: return

        val clase = Clase(
            claseid = id,
            seccion = spinnerSeccion.selectedItem.toString(),
            area = spinarea.selectedItem.toString(),
            tema = editTextText.text.toString()
        )

        ref.child(id).setValue(clase)
            .addOnSuccessListener {
                Toast.makeText(this, "Registrado", Toast.LENGTH_SHORT).show()
                editTextText.text.clear()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_LONG).show()
            }
    }
}