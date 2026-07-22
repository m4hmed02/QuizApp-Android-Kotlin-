package com.example.quizapp.model

data class Question(
    var id: Int,
    var question: String,
    var image: Int, // because we will it from the drawable and drawable store in int.
    var optionOne: String,
    var optionTwo: String,
    var optionThree: String,
    var optionFour: String,
    var correctOption: Int
)