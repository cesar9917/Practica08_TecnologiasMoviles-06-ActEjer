package com.cesar.repositoriofb

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class MostrarActivity : AppCompatActivity() {

    private lateinit var listaClases: ListView
    private lateinit var btnRegistrar: Button
    private lateinit var btnMostrar: Button

    private lateinit var spinnerSeccion: Spinner
    private lateinit var spinarea: Spinner

    private lateinit var ref: DatabaseReference
    private val datos = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mostrar)

        spinnerSeccion = findViewById(R.id.spinnerSeccion)
        spinarea = findViewById(R.id.spinarea)

        listaClases = findViewById(R.id.listaClases)
        btnRegistrar = findViewById(R.id.btnRegistrar)
        btnMostrar = findViewById(R.id.btnMostrar)

        spinnerSeccion.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                cargarDatos()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinarea.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                cargarDatos()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnRegistrar.setOnClickListener {
            finish()
        }

        btnMostrar.setOnClickListener {
            cargarDatos()
        }

        cargarDatos()
    }

    private fun cargarDatos() {

        val seccion = spinnerSeccion.selectedItem.toString()
        val area = spinarea.selectedItem.toString()

        ref = FirebaseDatabase.getInstance()
            .getReference("Clases")
            .child("Lecciones")

        ref.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                datos.clear()

                for (item in snapshot.children) {

                    val c = item.getValue(Clase::class.java)

                    if (c != null) {

                        val coincideSeccion = c.seccion == seccion
                        val coincideArea = c.area == area

                        if (coincideSeccion && coincideArea) {
                            datos.add(
                                "Sección: ${c.seccion}\n" +
                                        "Asignatura: ${c.area}\n" +
                                        "Tema: ${c.tema}"
                            )
                        }
                    }
                }

                listaClases.adapter = ArrayAdapter(
                    this@MostrarActivity,
                    android.R.layout.simple_list_item_1,
                    datos
                )
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }
}