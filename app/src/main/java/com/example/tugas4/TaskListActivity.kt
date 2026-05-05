package com.example.tugas4

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class TaskListActivity : AppCompatActivity() {
    private lateinit var databaseHelper: TaskDatabaseHelper
    private val taskAdapter = TaskAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_list)

        databaseHelper = TaskDatabaseHelper(this)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerTasks)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = taskAdapter

        findViewById<ImageButton>(R.id.buttonBack).setOnClickListener {
            finish()
        }

        findViewById<MaterialButton>(R.id.buttonAddTask).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        showTasks()
    }

    private fun showTasks() {
        val tasks = databaseHelper.getAllTasks()
        taskAdapter.submitList(tasks)

        val emptyText = findViewById<TextView>(R.id.textEmpty)
        emptyText.visibility = if (tasks.isEmpty()) View.VISIBLE else View.GONE
    }
}
