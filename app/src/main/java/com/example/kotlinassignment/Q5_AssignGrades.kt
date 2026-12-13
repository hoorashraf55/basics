package com.example.kotlinassignment


import android.util.Log

fun assignGrades(scores: IntArray) {
    var bestScore = scores[0]

    for (score in scores) {
        if (score > bestScore) {
            bestScore = score
        }
    }

    for (i in scores.indices) {
        val score = scores[i]
        var grade = ""

        if (score >= bestScore - 10) {
            grade = "A"
        } else if (score >= bestScore - 20) {
            grade = "B"
        } else if (score >= bestScore - 30) {
            grade = "C"
        } else if (score >= bestScore - 40) {
            grade = "D"
        } else {
            grade = "F"
        }

        Log.d("Assignment", "Student ${i + 1}: $score - $grade")
    }
}