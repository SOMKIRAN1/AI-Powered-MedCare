package com.example.healthcare

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
class DoctorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor)

        val listView = findViewById<ListView>(R.id.listView)

        val doctors = arrayOf(
            "Dr. Sharma - Cardiologist (10 years)",
            "Dr. Mehta - Dermatologist (8 years)",
            "Dr. Singh - Neurologist (12 years)"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            doctors
        )

        listView.adapter = adapter
        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedDoctor = doctors[position]

            val intent = Intent(this, BookingActivity::class.java)
            intent.putExtra("doctor", selectedDoctor)
            startActivity(intent)
        }
    }
}