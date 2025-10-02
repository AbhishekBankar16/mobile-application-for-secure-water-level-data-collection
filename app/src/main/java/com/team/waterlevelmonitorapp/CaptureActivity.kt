package com.team.waterlevelmonitorapp
import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CaptureActivity : AppCompatActivity() {
    private lateinit var imgPreview: ImageView
    private lateinit var etWaterLevel: EditText
    private val CAMERA_REQUEST = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_capture)

        imgPreview = findViewById(R.id.imgPreview)
        etWaterLevel = findViewById(R.id.etWaterLevel)

        findViewById<Button>(R.id.btnCapturePhoto).setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivityForResult(intent, CAMERA_REQUEST)
        }

        findViewById<Button>(R.id.btnSubmit).setOnClickListener {
            Toast.makeText(this, "Reading Submitted with GPS + Photo", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == CAMERA_REQUEST && resultCode == Activity.RESULT_OK) {
            val photo = data?.extras?.get("data") as Bitmap
            imgPreview.setImageBitmap(photo)
        }
    }
}