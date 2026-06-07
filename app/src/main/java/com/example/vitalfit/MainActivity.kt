package com.example.vitalfit

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val streakView = findViewById<TextView>(R.id.streakText)
        val actionButton = findViewById<TextView>(R.id.primaryAction)
        var completed = false

        actionButton.setOnClickListener {
            completed = !completed
            actionButton.text = if (completed) "Sesion completada" else "Iniciar plan"
            streakView.text = if (completed) "8 dias" else "7 dias"
        }
    }
}
