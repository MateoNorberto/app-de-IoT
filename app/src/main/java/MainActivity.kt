package com.example.dasboardslg

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dasboardslg.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ejemplo de funcionalidad básica
        binding.btnMock.setOnClickListener {
            binding.btnMock.text = "Simulación activada"
        }
    }
}
