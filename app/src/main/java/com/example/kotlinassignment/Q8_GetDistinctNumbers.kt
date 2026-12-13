package com.example.kotlinassignment


import android.util.Log

fun getDistinctNumbers(array: IntArray) {
    var count = 0
    var output = ""

    for (i in array.indices) {
        var duplicate = false

        for (j in 0 until i) {
            if (array[i] == array[j]) {
                duplicate = true
            }
        }

        if (!duplicate) {
            count++
            output += "${array[i]} "
        }
    }

    Log.d("Assignment", "Distinct count: $count")
    Log.d("Assignment", "Distinct numbers: $output")
}
