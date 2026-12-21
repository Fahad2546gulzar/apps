package com.example.phone

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {
    private lateinit var display: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        display = findViewById(R.id.display)

        val keys = findViewById<GridLayout>(R.id.keys)
        for (i in 0 until keys.childCount) {
            val key = keys.getChildAt(i) as Button
            key.setOnClickListener { display.append(key.text) }
        }
        findViewById<Button>(R.id.delete).setOnClickListener {
            display.text = display.text.toString().dropLast(1)
        }
        findViewById<Button>(R.id.call).setOnClickListener { makeCall() }
    }

    private fun makeCall() {
        val number = display.text.toString()
        if (number.isEmpty()) {
            Toast.makeText(this, "Enter a number", Toast.LENGTH_SHORT).show()
        } else if (checkSelfPermission(Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.CALL_PHONE), 1)
        } else {
            startActivity(Intent(Intent.ACTION_CALL, Uri.parse("tel:" + Uri.encode(number))))
        }
    }

    override fun onRequestPermissionsResult(code: Int, permissions: Array<out String>, results: IntArray) {
        super.onRequestPermissionsResult(code, permissions, results)
        if (results.firstOrNull() == PackageManager.PERMISSION_GRANTED) makeCall()
    }
}
