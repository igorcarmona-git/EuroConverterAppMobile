package com.example.convertereuros

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.convertereuros.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupListeners()
    }

    private fun setupListeners() {
        binding.btConvertValue.setOnClickListener {
            //faz a leitura do valor digitado
            val euros = binding.etEuros.text.toString().trim()

            if (euros.isNotEmpty()) {
                val dolars = euros.toDouble() * 1.1
                    // forma antiga
                    // binding.tvDolars.text = "$dolars"
                    binding.tvDolars.text = getString(R.string.result_dolars, dolars) //forma nova
            } else {
                binding.etEuros.error = "This field can't be empty"
            }
        }
    }
}