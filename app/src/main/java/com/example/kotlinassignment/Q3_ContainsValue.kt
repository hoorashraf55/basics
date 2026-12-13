package com.example.kotlinassignment


import android.util.Log

fun containsValue(array: IntArray, target: Int) {
    var found = false

    for (number in array) {
        if (number == target) {
            found = true
        }
    }

    if (found) {
        Log.d("Assignment", "Yes")
    } else {
        Log.d("Assignment", "No")
    }
}