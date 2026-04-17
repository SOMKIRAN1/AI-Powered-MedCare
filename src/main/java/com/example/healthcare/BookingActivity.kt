package com.example.healthcare

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import android.util.Log
import android.os.Handler
import android.os.Looper

class BookingActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        // Initialize Firestore
        db = FirebaseFirestore.getInstance()

        // Get doctor name from previous screen
        val doctorName = intent.getStringExtra("doctor") ?: ""

        // UI elements
        val docText = findViewById<TextView>(R.id.doctorName)
        val date = findViewById<EditText>(R.id.date)
        val time = findViewById<EditText>(R.id.time)
        val bookBtn = findViewById<Button>(R.id.bookBtn)

        docText.text = doctorName

        // Button Click
        bookBtn.setOnClickListener {

            val userDate = date.text.toString().trim()
            val userTime = time.text.toString().trim()

            // ✅ Validation
            if (userDate.isEmpty() || userTime.isEmpty()) {
                Toast.makeText(this, "Please enter date & time", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Disable button to prevent multiple clicks
            bookBtn.isEnabled = false

            val appointment = hashMapOf(
                "doctor" to doctorName,
                "date" to userDate,
                "time" to userTime
            )

            // Save to Firebase
            db.collection("appointments")
                .add(appointment)
                .addOnSuccessListener {

                    Log.d("Booking", "Appointment saved")

                    // ✅ SUCCESS TOAST
                    Toast.makeText(
                        this,
                        "✅ Appointment Booked Successfully!",
                        Toast.LENGTH_LONG
                    ).show()

                    // Delay so user can see toast
                    Handler(Looper.getMainLooper()).postDelayed({
                        finish()
                    }, 2000)
                }
                .addOnFailureListener {

                    Log.e("Booking", "Error: ${it.message}")

                    bookBtn.isEnabled = true

                    Toast.makeText(
                        this,
                        "❌ Failed: ${it.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
    }
}