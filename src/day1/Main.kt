package day1

import java.io.File

fun main(args: Array<String>) {
    var currentValue = 50;
    var count = 0;
    val instructions = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day1\\input").inputStream();
    instructions.bufferedReader().forEachLine { instruction ->
        var adjustValue = instruction.substring(1).toInt();
        val isAdjustByZero = if (adjustValue == 0) {
            true;
        } else {
            false;
        }
        val isInitZero = if (currentValue == 0) {
            true;
        } else {
            false;
        }
        while (adjustValue > 100) {
            count++;
            adjustValue -= 100;
        }
        if (instruction.first() == 'L') {
            currentValue -= adjustValue;
        } else {
            currentValue += adjustValue;
        }
        if (currentValue == 0 && !isAdjustByZero) {
            count++;
        }
        if (currentValue < 0) {
            currentValue += 100;
            if (!isInitZero) {
                count++;
            }
        }
        if (currentValue > 99) {
            currentValue -= 100;
            if (!isInitZero) {
                count++;
            }
        }
    }
    println("Total count: $count");
}