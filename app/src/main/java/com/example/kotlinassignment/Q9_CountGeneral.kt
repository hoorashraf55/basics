package com.example.kotlinassignment


import android.util.Log

fun countGeneral(array: IntArray) {
    for (i in array.indices) {
        var appearedBefore = false

        for (j in 0 until i) {
            if (array[i] == array[j]) {
                appearedBefore = true
            }
        }

        if (!appearedBefore) {
            var count = 0

            for (j in array.indices) {
                if (array[i] == array[j]) {
                    count++
                }
            }

            Log.d("Assignment", "${array[i]}->$count")
        }
    }
}
