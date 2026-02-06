package day4

import java.io.File

fun main(args: Array<String>) {
    val puzzleInput: MutableList<MutableList<Boolean>> = mutableListOf();
    val rollsToRemove: MutableList<Pair<Int, Int>> = mutableListOf();
    val instructions = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day4\\input").inputStream();
    instructions.bufferedReader().forEachLine { line ->
        val row: MutableList<Boolean> = mutableListOf();
        line.forEach {character ->
            if (character == '@') {
                row.add(true);
            } else {
                row.add(false);
            }
        }
        puzzleInput.add(row);
    }
    // Input initialized in more readable manner, now to parse out how many.
    var outputCount = 0;
    var prevOutputCount = 0;
    do {
        prevOutputCount = outputCount;
        for (i in 0..<puzzleInput.size) {
            for (j in 0..<puzzleInput[i].size) {
                if (!puzzleInput[i][j]) {
                    // Not a roll, continue.
                    continue;
                }
                // Check each of the eight relative positions, first to see if they're valid, then to see if they have something there.
                /** This must be <4 */
                var adjacentsCount = 0;

                // Check valid directions.
                val upValid = i - 1 >= 0;
                val downValid = i + 1 < puzzleInput.size;
                val leftValid = j - 1 >= 0;
                val rightValid = j + 1 < puzzleInput[i].size;

                // Check adjacent combos.
                if (upValid) {
                    if (puzzleInput[i - 1][j]) {
                        adjacentsCount++;
                    }
                    if (leftValid) {
                        if (puzzleInput[i - 1][j - 1]) {
                            adjacentsCount++;
                        }
                    }
                    if (rightValid) {
                        if (puzzleInput[i - 1][j + 1]) {
                            adjacentsCount++;
                        }
                    }
                }
                if (downValid) {
                    if (puzzleInput[i + 1][j]) {
                        adjacentsCount++;
                    }
                    if (leftValid) {
                        if (puzzleInput[i + 1][j - 1]) {
                            adjacentsCount++;
                        }
                    }
                    if (rightValid) {
                        if (puzzleInput[i + 1][j + 1]) {
                            adjacentsCount++;
                        }
                    }
                }
                if (leftValid) {
                    if (puzzleInput[i][j - 1]) {
                        adjacentsCount++;
                    }
                }
                if (rightValid) {
                    if (puzzleInput[i][j + 1]) {
                        adjacentsCount++;
                    }
                }
                if (adjacentsCount < 4) {
                    rollsToRemove.add(Pair(i, j));
                    outputCount++;
                }
            }
        }
        // Remove rolls.
        for (pair in rollsToRemove) {
            puzzleInput[pair.first][pair.second] = false;
        }
        rollsToRemove.clear();
    } while (outputCount != prevOutputCount);
    println("Number valid rolls: ${outputCount}");
}