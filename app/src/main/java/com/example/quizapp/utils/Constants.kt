package com.example.quizapp.utils

import com.example.quizapp.R
import com.example.quizapp.model.Question

object Constants {

    const val USER_NAME = "user_name"
    const val TOTAL_QUESTIONS = "total_questions"
    const val SCORE = "correct_answers"

    fun getQuestion() : MutableList<Question> {

        val questions = mutableListOf<Question>()

        val ques1 = Question(
            1, "Which country does this flag belong to?",
            R.drawable.flag_uae, "Italy",
            "France", "UAE", "America",
            3
        )
        questions.add(ques1)

        val ques2 = Question(
            2, "Which country does this flag belong to?",
            R.drawable.flag_china, "China",
            "UAE", "Indonesia", "Sweden",
            1
        )
        questions.add(ques2)

        val ques3 = Question(
            3, "Which country does this flag belong to?",
            R.drawable.flag_india, "China",
            "India", "America", "Pakistan",
            2
        )
        questions.add(ques3)

        val ques4 = Question(
            4, "Which country does this flag belong to?",
            R.drawable.flag_france, "Pakistan",
            "India", "Argentina", "France",
            4
        )
        questions.add(ques4)

        val ques5 = Question(
            5, "Which country does this flag belong to?",
            R.drawable.flag_sweden, "France",
            "America", "Sweden", "China",
            3
        )
        questions.add(ques5)

        val ques6 = Question(
            6, "Which country does this flag belong to?",
            R.drawable.flag_america, "America",
            "Pakistan", "UAE", "India",
            1
        )
        questions.add(ques6)

        val ques7 = Question(
            7, "Which country does this flag belong to?",
            R.drawable.flag_argentina, "China",
            "UAE", "Argentina", "Sweden",
            3
        )
        questions.add(ques7)

        val ques8 = Question(
            8, "Which country does this flag belong to?",
            R.drawable.flag_philippines, "China",
            "Philippines", "America", "Pakistan",
            2
        )
        questions.add(ques8)

        val ques9 = Question(
            9, "Which country does this flag belong to?",
            R.drawable.flag_pakistan, "Pakistan",
            "India", "Argentina", "France",
            1
        )
        questions.add(ques9)

        val ques10 = Question(
            10, "Which country does this flag belong to?",
            R.drawable.flag_indonesia, "France",
            "America", "Indonesia", "China",
            3
        )
        questions.add(ques10)

        return questions
    }
}