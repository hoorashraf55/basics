package com.example.kotlinassignment


fun calculateEven(array: IntArray): Int {
    var sum = 0

    for (number in array) {
        if (number % 2 == 0) {
            sum += number
        }
    }

    return sum
}
