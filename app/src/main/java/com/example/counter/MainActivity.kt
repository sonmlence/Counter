package com.example.counter

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.counter.Prefs.PrefManager
import com.example.counter.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefManager: PrefManager
    private var counter = 0
    private var increasing = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        prefManager = PrefManager(this)
        counter = prefManager.getCounter()
        updateUI()

        binding.btnIncrease.setOnClickListener {
            if (increasing) {
                if (counter < 10) counter++
                if (counter == 10) increasing = false
            } else {
                if (counter > 0) counter--
                if (counter == 0) increasing = true
            }
            prefManager.saveCounter(counter)
            updateUI()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun updateUI() {
        binding.tvCounter.text = counter.toString()
        binding.btnIncrease.text = if (increasing) "+" else "−"
    }
}
