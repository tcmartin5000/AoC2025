package day6

import java.io.File

fun main(args: Array<String>) {
    var total: Long = 0;
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day6\\input").inputStream();
    val instructions: MutableList<CharArray> = mutableListOf();

    rawFile.bufferedReader().forEachLine { line ->
        instructions.add(line.toCharArray());
    }

    var valuesToOperateOn: Array<String> = Array<String>(instructions.size){""};
    for (i in instructions[0].size - 1 downTo 0) {
        for (j in 0..<instructions.size) {
            if (instructions[j][i] == ' ' || instructions[j][i] == '-') {
                valuesToOperateOn[j] += '0';
            } else if (instructions[j][i] == '+') {
                val finalValues = assembleValues(valuesToOperateOn);
                total += finalValues.sum();
                valuesToOperateOn = Array<String>(instructions.size){""};
            } else if (instructions[j][i] == '*') {
                val finalValues = assembleValues(valuesToOperateOn)
                total += finalValues.reduce{acc, value -> acc * value};
                valuesToOperateOn = Array<String>(instructions.size){""};
            } else {
                valuesToOperateOn[j] += instructions[j][i];
            }
        }
    }
    println(total);
}

fun assembleValues(arr: Array<String>): List<Long> {
    val outputArray: Array<String> = Array<String>(arr.size){""};
    for (i in 0..<arr.size - 1) {
        for (j in 0..arr[i].length-1) {
            if (arr[i][j] == '0') {
                continue;
            }
            outputArray[j] += arr[i][j];
        }
    }
    val outputList: MutableList<Long> = mutableListOf();
    for (str in outputArray) {
        if (str == "" || str.toLong() == 0L) {
            continue;
        } else {
            outputList.add(str.toLong());
        }
    }
    return outputList;
}

fun partOne() {
    var values: MutableList<MutableList<Long>> = mutableListOf();
    var operators: MutableList<Char> = mutableListOf();
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day6\\input").inputStream();
    val instructions: MutableList<String> = mutableListOf();
    var total: Long = 0;
    rawFile.bufferedReader().forEachLine { line ->
        instructions.add(line);
    }
    var hasInitializedRow = false;
    instructions[0].forEach{ character ->
        if (!hasInitializedRow) {
            if (character != ' ') {
                values.add(mutableListOf());
                hasInitializedRow = true;
            }
        } else {
            if (character == ' ') {
                hasInitializedRow = false;
            }
        }
    }
    instructions.forEach { line ->
        var value = "";
        var index = 0;
        var finalLine = false;
        var justIncremented = true;
        var hasAddedValues = false;
        line.forEach { char ->
            if (char == '+' || char == '*') {
                finalLine = true;
            }
            if (char == ' ') {
                if (!hasAddedValues) {
                    return@forEach;
                }
                if (!justIncremented) {
                    if (!finalLine) {
                        value = "";
                        justIncremented = true;
                        index++;
                    } else if (value != "") {
                        justIncremented = true;
                        value = "";
                    }
                } else {
                    return@forEach;
                }
            } else {
                hasAddedValues = true;
                value += char;
                if (!finalLine) {
                    if (justIncremented) {
                        values[index].add(value.toLong())
                    } else {
                        values[index][values[index].lastIndex] = value.toLong();
                    }
                } else {
                    if (value != "") {
                        operators.add(value.toCharArray()[0]);
                    }
                }
                justIncremented = false;
            }
        }
    }
    for (i in 0..<values.size) {
        if (operators[i] == '+') {
            total += values[i].sum();
        } else if (operators[i] == '*') {
            total += values[i].reduce { acc, value -> acc * value };
        }
    }
    println(total);
}