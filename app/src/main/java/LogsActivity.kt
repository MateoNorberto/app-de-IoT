package com.example.simpledashboard.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.simpledashboard.databinding.ActivityLogsBinding
import com.example.simpledashboard.model.LogItem
import com.example.simpledashboard.adapter.LogAdapter

class LogsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLogsBinding
    private val logs = mutableListOf<LogItem>()
    private lateinit var adapter: LogAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLogsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar RecyclerView
        adapter = LogAdapter(logs)
        binding.rvLogs.layoutManager = LinearLayoutManager(this)
        binding.rvLogs.adapter = adapter

        // Ejemplo de log para mostrar en la lista
        addLog(LogItem("2025-11-10 12:45:00", "Luz: 80 | Sonido: 35 | LED Azul: ON | LED Rojo: OFF"))

        // Botón Exportar CSV (opcional)
        binding.btnExportCsv.setOnClickListener {
            exportCsv()
        }
    }

    // Agrega un nuevo log a la lista y actualiza la vista
    private fun addLog(log: LogItem) {
        logs.add(log)
        adapter.notifyItemInserted(logs.size - 1)
        binding.rvLogs.scrollToPosition(logs.size - 1)
    }

    // Ejemplo de función exportar CSV
    private fun exportCsv() {
        // Implementa aquí si deseas exportar los logs a CSV
    }
}
