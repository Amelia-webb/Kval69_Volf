package com.example.kval69_volf

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Random1 : AppCompatActivity() {

    private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_random1)
        textView = findViewById(R.id.textView)
    }

    fun countMe(view: View) {
        val countString = textView.text.toString()
        var count: Int = Integer.parseInt(countString)
        count++
        textView.text = count.toString();
    }

    fun subtractMe(view: View) {
        val subtractString = textView.text.toString()
        var count: Int = Integer.parseInt(subtractString)
        count--
        textView.text = count.toString();
    }

    fun randomMe(view: View) {
        val randomIntent =
            Intent (this, Random2::class.java)
        val countString = textView.text.toString()
        val count = Integer.parseInt(countString)
        randomIntent.putExtra(Random2.TOTAL_COUNT, count)
        startActivity(randomIntent)
    }
}