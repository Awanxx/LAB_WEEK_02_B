package com.example.lab_week_02_b

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity2 : AppCompatActivity() {

    companion object {
        const val COLOR_KEY = "COLOR_KEY"
        const val ERROR_KEY = "ERROR_KEY"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)   // layout kamu

        if (intent != null) {
            val colorCode = intent.getStringExtra(COLOR_KEY)

            val backgroundScreen =
                findViewById<ConstraintLayout>(R.id.background_screen)

            try {
                // coba ubah background sesuai kode warna
                backgroundScreen.setBackgroundColor(Color.parseColor("#$colorCode"))
            } catch (ex: IllegalArgumentException) {
                // kalau error, kirim balik ke MainActivity
                Intent().let { errorIntent ->
                    errorIntent.putExtra(ERROR_KEY, true)
                    setResult(Activity.RESULT_OK, errorIntent)
                    finish() // tutup activity ini
                }
                return // keluar biar ga lanjut ke bawah
            }

            val resultMessage =
                findViewById<TextView>(R.id.color_code_result_message)

            resultMessage.text = getString(
                R.string.color_code_result_message,
                colorCode?.uppercase()
            )
        }
    }
}
