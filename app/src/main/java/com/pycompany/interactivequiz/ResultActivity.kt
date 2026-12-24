
package com.pycompany.interactivequiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)

        findViewById<TextView>(R.id.txtScore).text = "$score / $total"

        findViewById<TextView>(R.id.txtMessage).text = when {
            score == total -> "Excellent!"
            score >= 3 -> "Good job!"
            else -> "Try again!"
        }

        findViewById<Button>(R.id.btnRetry).setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
            finish()
        }
    }
}