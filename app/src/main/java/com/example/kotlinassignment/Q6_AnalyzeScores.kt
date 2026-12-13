package com.example.kotlinassignment

import android.util.Log

fun analyzeScores(scores: IntArray) {
    if (scores.isEmpty()) {
        return
    }

    var sum = 0

    for (score in scores) {
        sum += score
    }

    val average = sum.toDouble() / scores.size

    var above = 0
    var below = 0
    var equal = 0

    for (score in scores) {
        if (score > average) {
            above++
        } else if (score < average) {
            below++
        } else {
            equal++
        }
    }

    Log.d("Assignment", "Average: $average")
    Log.d("Assignment", "Above average: $above")
    Log.d("Assignment", "Below average: $below")
    Log.d("Assignment", "Equal average: $equal")
}
