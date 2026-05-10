package com.example.juegotrivia

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DevActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dev)

        findViewById<Button>(R.id.btnVolverDev).setOnClickListener {
            finish()
        }
    }
}