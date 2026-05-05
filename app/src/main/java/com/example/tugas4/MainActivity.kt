package com.example.tugas4

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    private lateinit var databaseHelper: TaskDatabaseHelper
    private lateinit var titleInput: EditText
    private lateinit var descriptionInput: EditText
    private lateinit var prioritySpinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        databaseHelper = TaskDatabaseHelper(this)
        titleInput = findViewById(R.id.inputTitle)
        descriptionInput = findViewById(R.id.inputDescription)
        prioritySpinner = findViewById(R.id.spinnerPriority)

        setupPrioritySpinner()

        findViewById<MaterialButton>(R.id.buttonSave).setOnClickListener {
            saveTask()
        }

        findViewById<MaterialButton>(R.id.buttonOpenList).setOnClickListener {
            openTaskList()
        }
    }

    private fun setupPrioritySpinner() {
        val priorities = listOf("Rendah", "Sedang", "Tinggi")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, priorities)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        prioritySpinner.adapter = adapter
        prioritySpinner.setSelection(1)
    }

    private fun saveTask() {
        val title = titleInput.text.toString().trim()
        val description = descriptionInput.text.toString().trim()
        val priority = prioritySpinner.selectedItem.toString()

        if (title.isEmpty()) {
            titleInput.error = "Judul tugas tidak boleh kosong"
            titleInput.requestFocus()
            return
        }

        if (description.isEmpty()) {
            descriptionInput.error = "Deskripsi tidak boleh kosong"
            descriptionInput.requestFocus()
            return
        }

        val result = databaseHelper.insertTask(title, description, priority)
        if (result > 0) {
            Toast.makeText(this, "Tugas berhasil disimpan", Toast.LENGTH_SHORT).show()
            titleInput.text.clear()
            descriptionInput.text.clear()
            prioritySpinner.setSelection(1)
            openTaskList()
        } else {
            Toast.makeText(this, "Gagal menyimpan tugas", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openTaskList() {
        startActivity(Intent(this, TaskListActivity::class.java))
    }
}
