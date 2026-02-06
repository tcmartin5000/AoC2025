package day3

import java.io.File

fun main(args: Array<String>) {
    /*val instructions = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day3\\input").inputStream();
    val UTF_OFFSET = 48;
    val numbersToSum: MutableList<Int> = mutableListOf();
    var numOne = -1;
    var numTwo = -1;
    instructions.bufferedReader().forEachLine { rowOfNumbers ->
        rowOfNumbers.forEach { number ->
            // Initial case
            if (numOne < 0) {
                numOne = number.code - UTF_OFFSET;
            } else if (numTwo < 0) {
                numTwo = number.code - UTF_OFFSET;
            } else {
                val currentNumber = "${numOne}${numTwo}".toInt();
                val nextNumber = "${numTwo}${number.code - UTF_OFFSET}".toInt();
                if (currentNumber < nextNumber) {
                    numOne = numTwo;
                    numTwo = number.code - UTF_OFFSET;
                } else {
                    val alternateNextNumber = "${numOne}${number.code - UTF_OFFSET}".toInt();
                    if (currentNumber < alternateNextNumber) {
                        numTwo = number.code - UTF_OFFSET;
                    }
                }
            }
        }
        numbersToSum.add("${numOne}${numTwo}".toInt());
        numOne = -1;
        numTwo = -1;
    }
    println("Sum: ${numbersToSum.sum()}");*/

    val instructions = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day3\\input").inputStream();
    val UTF_OFFSET = 48;
    val numbersToSum: MutableList<Long> = mutableListOf();
    val currentHighest: IntArray = intArrayOf(-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1);
    var isInitializing: Boolean = false;
    instructions.bufferedReader().forEachLine { rowOfNumbers ->
        rowOfNumbers.forEach { number ->
            // Initialization case.
            for (i in 0..<currentHighest.size) {
                if (currentHighest[i] == -1) {
                    currentHighest[i] = number.code - UTF_OFFSET;
                    isInitializing = true;
                    break;
                }
            }
            if (isInitializing) {
                isInitializing = false;
                return@forEach;
            }
            val numbersToCheck: MutableList<Long> = mutableListOf();
            // Final case is the current value
            numbersToCheck.add("${currentHighest[0]}${currentHighest[1]}${currentHighest[2]}${currentHighest[3]}${currentHighest[4]}${currentHighest[5]}${currentHighest[6]}${currentHighest[7]}${currentHighest[8]}${currentHighest[9]}${currentHighest[10]}${currentHighest[11]}".toLong());
            // Now begin the search.
            var stringToBuild: String = "";
            for (i in 0..<currentHighest.size) {
                for (j in 0..<currentHighest.size) {
                    if (i == j) {
                        continue;
                    } else {
                        stringToBuild += "${currentHighest[j]}"
                    }
                }
                stringToBuild += "$number";
                numbersToCheck.add(stringToBuild.toLong());
                stringToBuild = "";
            }
            val highest = numbersToCheck.max();
            val highestString = "$highest";
            for (i in 0..<currentHighest.size) {
                currentHighest[i] = highestString[i].code - UTF_OFFSET;
            }
        }
        numbersToSum.add("${currentHighest[0]}${currentHighest[1]}${currentHighest[2]}${currentHighest[3]}${currentHighest[4]}${currentHighest[5]}${currentHighest[6]}${currentHighest[7]}${currentHighest[8]}${currentHighest[9]}${currentHighest[10]}${currentHighest[11]}".toLong())
        for (i in 0..<currentHighest.size) {
            currentHighest[i] = -1;
        }
    }
    println("Sum: ${numbersToSum.sum()}");
}