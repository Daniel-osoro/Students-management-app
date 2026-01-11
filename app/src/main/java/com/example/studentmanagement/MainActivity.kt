package com.example.studentmanagement

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.semantics.text



class MainActivity : AppCompatActivity() {

    lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize DBHelper
        db = DBHelper(this)

        // UI elements
        val idField = findViewById<EditText>(R.id.id)
        val nameField = findViewById<EditText>(R.id.name)
        val ageField = findViewById<EditText>(R.id.age)
        val courseField = findViewById<EditText>(R.id.course)

        val addButton = findViewById<Button>(R.id.add)
        val viewButton = findViewById<Button>(R.id.view)
        val updateButton = findViewById<Button>(R.id.update)
        val deleteButton = findViewById<Button>(R.id.delete)

        // Add student
        addButton.setOnClickListener {
            val name = nameField.text.toString()
            val age = ageField.text.toString()
            val course = courseField.text.toString()

            if (name.isEmpty() || age.isEmpty() || course.isEmpty()) {
                showToast("Please fill all fields")
            } else {
                val ok = db.add(name, age, course)
                showToast(ok)
                clearFields(idField, nameField, ageField, courseField)
            }
        }

        // View all students
        viewButton.setOnClickListener {
            val data = db.view()
            val s = StringBuilder()
            while (data.moveToNext()) {
                s.append("ID: ${data.getString(0)}\n")
                s.append("Name: ${data.getString(1)}\n")
                s.append("Age: ${data.getString(2)}\n")
                s.append("Course: ${data.getString(3)}\n\n")
            }

            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Students")
                .setMessage(if (s.isEmpty()) "No students found" else s.toString())
                .setPositiveButton("OK", null)
                .show()
        }

        // Update student
        updateButton.setOnClickListener {
            val id = idField.text.toString()
            val name = nameField.text.toString()
            val age = ageField.text.toString()
            val course = courseField.text.toString()

            if (id.isEmpty()) {
                showToast("Please enter the ID to update")
            } else {
                val ok = db.update(id, name, age, course)
                showToast(ok)
                clearFields(idField, nameField, ageField, courseField)
            }
        }

        // Delete student
        deleteButton.setOnClickListener {
            val id = idField.text.toString()
            if (id.isEmpty()) {
                showToast("Please enter the ID to delete")
            } else {
                val ok = db.delete(id)
                showToast(ok)
                clearFields(idField, nameField, ageField, courseField)
            }
        }
    }

    // Toast helper for boolean status
    private fun showToast(ok: Boolean) {
        Toast.makeText(this, if (ok) "Success" else "Failed", Toast.LENGTH_SHORT).show()
    }

    // NEW: Toast helper for text messages (This fixes your error)
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    // Clear all input fields
    private fun clearFields(vararg fields: EditText) {
        for (f in fields) f.text.clear()
    }
}
