package com.example.kotlinassignment


import android.util.Log

fun reverseArray(array: IntArray) {
    var output = ""

    for (i in array.size - 1 downTo 0) {
        output += "${array[i]} "
    }

    Log.d("Assignment", "Reversed: $output")
}