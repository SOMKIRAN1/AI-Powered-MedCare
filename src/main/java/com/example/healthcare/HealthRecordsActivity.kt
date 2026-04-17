package com.example.healthcare

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class HealthRecordsActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var list: ArrayList<String>
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_health_records)

        db = FirebaseFirestore.getInstance()

        val input = findViewById<EditText>(R.id.recordInput)
        val saveBtn = findViewById<Button>(R.id.saveBtn)
        val listView = findViewById<ListView>(R.id.listViewRecords)

        list = ArrayList()
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, list)
        listView.adapter = adapter

        loadRecords()

        saveBtn.setOnClickListener {

            val record = input.text.toString().trim()

            if (record.isEmpty()) {
                Toast.makeText(this, "Enter record", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val data = hashMapOf(
                "record" to record
            )

            db.collection("health_records")
                .add(data)
                .addOnSuccessListener {

                    Toast.makeText(this, "✅ Record Saved", Toast.LENGTH_SHORT).show()
                    input.setText("")
                    loadRecords()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "❌ Error: ${it.message}", Toast.LENGTH_SHORT).show()
                }
        }
    }

    private fun loadRecords() {

        db.collection("health_records")
            .get()
            .addOnSuccessListener { result ->

                list.clear()

                for (doc in result) {
                    val record = doc.getString("record")
                    list.add("📝 $record")
                }

                if (list.isEmpty()) {
                    list.add("No records found")
                }

                adapter.notifyDataSetChanged()
            }
    }
}