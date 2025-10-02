package com.team.waterlevelmonitorapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnFieldStaff).setOnClickListener {
            startActivity(Intent(this, CaptureActivity::class.java))
        }

        findViewById<Button>(R.id.btnSupervisor).setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
        }
    }
}
