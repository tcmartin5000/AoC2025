package day10

import java.io.File

fun main(args: Array<String>) {
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day10\\input").inputStream();

}

fun areArraysTheSame(array1: Array<Boolean>, array2: Array<Boolean>): Boolean {
    if (array1.size != array2.size) {
        return false;
    }

    for (i in 0..<array1.size) {
        if (array1[i] == array2[i]) {
            continue;
        } else {
            return false;
        }
    }

    return true;
}

fun partOne() {
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day10\\input").inputStream();
    val goalStates: MutableList<Array<Boolean>> = mutableListOf();
    val buttons: MutableList<List<Array<Boolean>>> = mutableListOf();
    var sum = 0;

    rawFile.bufferedReader().forEachLine { line ->
        var updatedLine = line;
        val goalState = line.substring(1, line.indexOf(']'));
        val goalStateArray: Array<Boolean> = Array(goalState.length) { false };
        for (i in 0..<goalState.length) {
            goalStateArray[i] = goalState[i] != '.';
        }
        goalStates.add(goalStateArray);

        val instructions: MutableList<Array<Boolean>> = mutableListOf();
        while (updatedLine.indexOf('(') != -1) {
            updatedLine = updatedLine.substring(updatedLine.indexOf('(') + 1);
            val instruction = updatedLine.take(updatedLine.indexOf(')'));
            val splitInstruction = instruction.split(',');
            val highestValue = splitInstruction.sortedDescending()[0].toInt();
            val instructionArray: Array<Boolean> = Array(highestValue + 1) { false };

            for (value in splitInstruction) {
                instructionArray[value.toInt()] = true;
            }
            instructions.add(instructionArray);
        }
        buttons.add(instructions);
    }

    for (i in 0..<goalStates.size) {
        if (!goalStates[i].contains(true)) {
            continue;
        }

        var currentStates: List<Array<Boolean>>;
        var nextStates: MutableList<Array<Boolean>> = mutableListOf();

        for (j in 0..<buttons[i].size) {
            val state: Array<Boolean> = Array(goalStates[i].size) { false };
            for (k in 0..<buttons[i][j].size) {
                state[k] = buttons[i][j][k];
            }
            nextStates.add(state);
        }

        currentStates = nextStates.toList();
        nextStates = mutableListOf();
        sum++;

        var isContinueLooping = true;

        for (state in currentStates) {
            if (areArraysTheSame(state, goalStates[i])) {
                isContinueLooping = false;
            }
        }

        while (isContinueLooping) {
            for (state in currentStates) {
                var modifiedState: Array<Boolean>;
                for (button in buttons[i]) {
                    modifiedState = state.copyOf();
                    for (index in 0..<button.size) {
                        if (button[index]) {
                            modifiedState[index] = !modifiedState[index]
                        }
                    }
                    nextStates.add(modifiedState);
                }
            }

            currentStates = nextStates.toList();
            nextStates = mutableListOf();
            sum++;

            for (state in currentStates) {
                if (areArraysTheSame(state, goalStates[i])) {
                    isContinueLooping = false;
                }
            }
        }
    }

    println(sum);
}