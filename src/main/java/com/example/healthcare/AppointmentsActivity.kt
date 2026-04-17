package com.example.healthcare

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class AppointmentsActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var listView: ListView
    private lateinit var list: ArrayList<String>
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appointments)

        db = FirebaseFirestore.getInstance()

        listView = findViewById(R.id.listViewAppointments)
        list = ArrayList()

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, list)
        listView.adapter = adapter

        loadAppointments()
    }

    private fun loadAppointments() {

        db.collection("appointments")
            .get()
            .addOnSuccessListener { result ->

                list.clear()

                for (document in result) {
                    val doctor = document.getString("doctor")
                    val date = document.getString("date")
                    val time = document.getString("time")

                    val item = "👨‍⚕️ $doctor\n📅 $date\n⏰ $time"
                    list.add(item)
                }

                adapter.notifyDataSetChanged()
            }
    }
}