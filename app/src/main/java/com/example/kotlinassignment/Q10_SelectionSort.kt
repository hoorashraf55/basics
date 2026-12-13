package com.example.kotlinassignment


import android.util.Log

fun selectionSort(array: IntArray) {
    for (i in array.indices) {
        var minIndex = i

        for (j in i + 1 until array.size) {
            if (array[j] < array[minIndex]) {
                minIndex = j
            }
        }

        val temp = array[i]
        array[i] = array[minIndex]
        array[minIndex] = temp
    }

    Log.d("Assignment", "Sorted: ${array.contentToString()}")
}
