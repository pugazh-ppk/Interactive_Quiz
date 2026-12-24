package com.pycompany.interactivequiz

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

class QuizActivity : AppCompatActivity() {

    private val questions = listOf(
        Question("Which language are we using for this app?",
            listOf("Python", "Kotlin", "JavaScript", "C"), 1),
        Question("Which file type is used for this screen design?",
            listOf("XML", "HTML", "CSS", "JSON"), 0),
        Question("Which tool is used to build Android apps?",
            listOf("Photoshop", "MS Word", "Android Studio", "Excel"), 2),
        Question("Which keyword creates a read-only variable in Kotlin?",
            listOf("var", "let", "int", "val"), 3),
        Question("Which company develops Android?",
            listOf("Apple", "Google", "Nokia", "IBM"), 1)
    )

    private var index = 0
    private var score = 0

    private lateinit var txtProgress: TextView
    private lateinit var quizProgress: ProgressBar
    private lateinit var txtQuestion: TextView
    private lateinit var options: List<Button>
    private lateinit var btnNext: Button
    private var defaultTint: ColorStateList? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        txtProgress = findViewById(R.id.txtProgress)
        quizProgress = findViewById(R.id.quizProgress)
        txtQuestion = findViewById(R.id.txtQuestion)
        btnNext = findViewById(R.id.btnNext)
        options = listOf(
            findViewById(R.id.option1),
            findViewById(R.id.option2),
            findViewById(R.id.option3),
            findViewById(R.id.option4)
        )
        defaultTint = options[0].backgroundTintList

        options.forEachIndexed { i, button ->
            button.setOnClickListener { checkAnswer(i) }
        }

        btnNext.setOnClickListener {
            if (index < questions.size - 1) {
                index++
                showQuestion()
            } else {
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
                finish()
            }
        }

        showQuestion()
    }

    private fun showQuestion() {
        val question = questions[index]

        txtProgress.text = "Question ${index + 1} of ${questions.size}"
        quizProgress.max = questions.size
        quizProgress.progress = index + 1
        txtQuestion.text = question.text

        options.forEachIndexed { i, button ->
            button.text = question.options[i]
            button.isEnabled = true
            button.backgroundTintList = defaultTint
        }

        btnNext.isEnabled = false
        btnNext.text =
            if (index == questions.size - 1) "See Result" else "Next Question"
    }

    private fun checkAnswer(selected: Int) {
        val correct = questions[index].correctIndex

        options.forEach { it.isEnabled = false }
        paint(options[correct], "#2E7D32")

        if (selected == correct) {
            score++
        } else {
            paint(options[selected], "#C62828")
        }

        btnNext.isEnabled = true
    }

    private fun paint(button: Button, color: String) {
        button.backgroundTintList =
            ColorStateList.valueOf(Color.parseColor(color))
        button.setTextColor(Color.WHITE)
    }
}