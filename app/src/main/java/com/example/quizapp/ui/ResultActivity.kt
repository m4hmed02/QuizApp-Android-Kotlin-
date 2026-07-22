package com.example.quizapp.ui

import android.content.Intent
import android.os.Bundle
import android.provider.SyncStateContract
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizapp.MainActivity
import com.example.quizapp.R
import com.example.quizapp.utils.Constants

class ResultActivity : AppCompatActivity() {

    private lateinit var resultUserName : TextView
    private lateinit var scoreTextView : TextView
    private lateinit var finishButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        resultUserName = findViewById(R.id.resultUsernameTextView)
        scoreTextView = findViewById(R.id.scoreTextView)
        finishButton = findViewById(R.id.resultFinishButton)

        val totalQuestions = intent.getStringExtra(Constants.TOTAL_QUESTIONS)
        val userName = intent.getStringExtra(Constants.USER_NAME)
        val score = intent.getStringExtra(Constants.SCORE)

        resultUserName.text = userName.toString()
        scoreTextView.text = "Your score is $score out of $totalQuestions"

        finishButton.setOnClickListener {
            Intent(this, MainActivity::class.java).also {
                startActivity(it)
                finish()
            }
        }
    }
}