package com.example.kotlinassignment


fun getMin(array: IntArray): Int {
    var min = array[0]

    for (i in array) {
        if (i < min) {
            min = i
        }
    }

    return min
}
