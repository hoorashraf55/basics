
package com.example.kotlinassignment

import android.app.Activity
import android.os.Bundle
import android.util.Log

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("Assignment", "Question 1")
        Log.d("Assignment", "Minimum: ${getMin(intArrayOf(8, 0, 1, 5))}")

        Log.d("Assignment", "Question 2")
        Log.d("Assignment", "Second Smallest: ${getSecondSmallest(intArrayOf(1, 9, 0, 5, 4, 2))}")

        Log.d("Assignment", "Question 3")
        containsValue(intArrayOf(8, 0, 1, 5), 1)

        Log.d("Assignment", "Question 4")
        Log.d("Assignment", "Even Sum: ${calculateEven(intArrayOf(1, 4, 2, 5, -1, 8))}")

        Log.d("Assignment", "Question 5")
        assignGrades(intArrayOf(40, 55, 70, 58))

        Log.d("Assignment", "Question 6")
        analyzeScores(intArrayOf(8, 5, 1, 3))

        Log.d("Assignment", "Question 7")
        reverseArray(intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10))

        Log.d("Assignment", "Question 8")
        getDistinctNumbers(intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2))

        Log.d("Assignment", "Question 9")
        countGeneral(intArrayOf(1, 2, 3, 1, 3, 6))

        Log.d("Assignment", "Question 10")
        selectionSort(intArrayOf(1, 0, 3, 6, 2, 5))
    }
}
