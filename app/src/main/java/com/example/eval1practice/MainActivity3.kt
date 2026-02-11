package com.example.eval1practice

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.eval1practice.databinding.ActivityMain3Binding

class MainActivity3 : AppCompatActivity() {
    private lateinit var binding: ActivityMain3Binding

    private var launcher: ActivityResultLauncher<Intent> = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
            result -> if (result.resultCode == RESULT_OK && result.data != null) {
                val update = result.data!!.getSerializableExtra("user") as? UserSerial
                logUser(update!!)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val user = intent.getSerializableExtra("user") as? UserSerial
        user?.let {
            Log.d("user_log", it.name)
            Log.d("user_log", it.email)
            Log.d("user_log", it.id)
        }

        binding.testResult.setOnClickListener {
            launcher.launch(Intent(this, ResultActivity::class.java))
        }
    }

    private fun logUser(user: UserSerial) {
        Log.d("user_log", user.name)
        Log.d("user_log", user.email)
        Log.d("user_log", user.id)
    }
}
