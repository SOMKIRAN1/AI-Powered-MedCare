package com.example.healthcare

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class DashboardActivity : AppCompatActivity() {


        private lateinit var auth: FirebaseAuth


        @SuppressLint("MissingInflatedId")
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_dashboard)

            auth = FirebaseAuth.getInstance()

            val logoutBtn = findViewById<Button>(R.id.logoutBtn)
            val btnDoctors = findViewById<Button>(R.id.btnDoctors)
            val btnAppointments = findViewById<Button>(R.id.btnAppointments)
            val btnRecords = findViewById<Button>(R.id.btnRecords)




            btnDoctors.setOnClickListener {
                startActivity(Intent(this, DoctorActivity::class.java))
            }
            btnAppointments.setOnClickListener {
                startActivity(Intent(this, AppointmentsActivity::class.java))
            }
            logoutBtn.setOnClickListener {
                auth.signOut()
                startActivity(Intent(this, MainActivity::class.java))

                finish()
            }
            btnRecords.setOnClickListener {
                startActivity(Intent(this, HealthRecordsActivity::class.java))
            }
        }
    }
