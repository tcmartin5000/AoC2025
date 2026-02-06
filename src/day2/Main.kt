package day2

import java.io.File

fun main(args: Array<String>) {
    // Part 2, which I accidentally did first when I misread what Part 1 was asking about lol.
        val instructions: List<String> = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day2\\input").inputStream().bufferedReader().use { it.readText() }.split(',');
        val invalidIds: MutableList<Long> = mutableListOf();
        instructions.forEach {instruction ->
            for (i in instruction.substringBefore('-').toLong()..instruction.substring(instruction.indexOf('-') + 1).toLong()) {
                val currentNumber: String = i.toString();
                for (j in 1..(currentNumber.length/2)) {
                    val substring = currentNumber.take(j);
                    var isValid: Boolean = true;
                    for (k in 0..<currentNumber.length step j) {
                        if (/*Is an odd number that won't fit.*/currentNumber.length < k+j) {
                        isValid = false;
                    }
                    else if (/*Is not a repeat.*/currentNumber.substring(k, k+j) != substring) {
                        isValid = false;
                    }
                }
                if (isValid) {
                    invalidIds.add(currentNumber.toLong())
                    break;
                }
            }
        }
    }
    println("Sum: ${invalidIds.sum()}");

/*  Part 1
    val instructions: List<String> =
        File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day2\\input").inputStream().bufferedReader().use { it.readText() }
            .split(',');
    val invalidIds: MutableList<Long> = mutableListOf();
    instructions.forEach { instruction ->
        for (i in instruction.substringBefore('-').toLong()..instruction.substring(instruction.indexOf('-') + 1)
            .toLong()) {
            val currentNumber: String = i.toString();
            val substring = currentNumber.take(currentNumber.length / 2);
            var isValid: Boolean = true;
            if (currentNumber.length != substring.length * 2) {
                isValid = false;
            } else if (currentNumber.substring(substring.length) != substring) {
                isValid = false;
            }
            if (isValid) {
                invalidIds.add(currentNumber.toLong())
            }
        }
    }
    println("Sum: ${invalidIds.sum()}");*/
}