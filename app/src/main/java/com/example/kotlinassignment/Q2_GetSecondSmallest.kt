package com.example.kotlinassignment


fun getSecondSmallest(array: IntArray): Int {
    var smallest = Int.MAX_VALUE
    var secondSmallest = Int.MAX_VALUE

    for (number in array) {
        if (number < smallest) {
            secondSmallest = smallest
            smallest = number
        } else if (number < secondSmallest) {
            secondSmallest = number
        }
    }

    return secondSmallest
}
