package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizapp.ui.QuestionsActivity
import com.example.quizapp.utils.Constants

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.userName)
        val startButton: Button = findViewById(R.id.startButton)

        startButton.setOnClickListener {
            if(editText.text.isNotEmpty()) {
                Intent(this@MainActivity, QuestionsActivity::class.java).also{
                    it.putExtra(Constants.USER_NAME, editText.text.toString())
                    startActivity(it)
                    finish()
                }
            }else {
                Toast.makeText(this@MainActivity, "Enter Your Name",Toast.LENGTH_SHORT).show()
            }
        }
    }
}