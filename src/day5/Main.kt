package day5

import java.io.File

fun main(args: Array<String>) {
    partTwo();
}

fun partOne() {
    val validValues: MutableList<Pair<Long, Long>> = mutableListOf();
    var hasValidValuesFilled: Boolean = false;
    var countOfValidValues: Long = 0;
    val instructions = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day5\\input").inputStream();
    instructions.bufferedReader().forEachLine { line ->
        if (line == "") {
            hasValidValuesFilled = true;
            return@forEachLine;
        }

        if (!hasValidValuesFilled) {
            val initValue: Long = line.substringBefore('-').toLong();
            val endValue: Long = line.substringAfter('-').toLong();
            validValues.add(Pair(initValue, endValue));
        }

        if (hasValidValuesFilled) {
            var increment: Boolean = false;
            validValues.forEach { pair ->
                if (line.toLong() >= pair.first && line.toLong() <= pair.second) {
                    increment = true;
                }
            }
            if (increment) {
                countOfValidValues++;
            }
        }
    }
    println("Count of valid values: $countOfValidValues");
}

fun partTwo() {
    var validValues: MutableList<LongRange> = mutableListOf();
    var hasValidValuesFilled: Boolean = false;
    val instructions = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day5\\input").inputStream();
    instructions.bufferedReader().forEachLine { line ->
        if (line == "") {
            hasValidValuesFilled = true;
            return@forEachLine;
        }

        if (!hasValidValuesFilled) {
            val initValue: Long = line.substringBefore('-').toLong();
            val endValue: Long = line.substringAfter('-').toLong();
            validValues.add(initValue..endValue);
        }

        if (hasValidValuesFilled) {
            return@forEachLine;
        }
    }
    validValues.sortBy{it.first};
    val invalidRange = Long.MIN_VALUE..Long.MIN_VALUE+1;
    for (i in 0..<validValues.size) {
        if (validValues[i] == invalidRange) {
            continue;
        }
        for (j in i+1..<validValues.size) {
            if (validValues[i] == validValues[j]) {
                validValues[j] = invalidRange;
                continue;
            }
            if (validValues[i].last >= validValues[j].first ||
                validValues[i].last >= validValues[j].last) {
                validValues[i] = validValues[i].first..(if (validValues[i].last > validValues[j].last) validValues[i].last else validValues[j].last);
                validValues[j] = invalidRange;
            }
        }
    }

    var finalCount: Long = 0;

    for (range in validValues) {
        if (range == invalidRange) {
            continue;
        }
        finalCount += range.last - range.first + 1;
    }

    println("Count of valid values: $finalCount");
}