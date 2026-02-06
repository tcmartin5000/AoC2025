package day7

import java.io.File
import java.util.Stack

fun main(args: Array<String>) {
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day7\\input").inputStream();
    val instructions: MutableList<CharArray> = mutableListOf();
    rawFile.bufferedReader().forEachLine { line ->
        instructions.add(line.toCharArray());
    }

    var parentNode: Node = Node(index = instructions[0].indexOf('S'));
    val initIndex: Int = parentNode.getIndex();
    var listOfLeafNodes: List<Node> = listOf();
    val listOfUsedNodes: MutableList<Node> = mutableListOf();

    for (row in instructions) {
        if (row.contains('S')) {
            continue;
        }

        if (listOfLeafNodes.isEmpty()) {
            for (i in 0..<row.size) {
                if (row[i] == '^' && i == initIndex) {
                    val initNode: Node = Node(index = i, parents = 1);
                    listOfLeafNodes = listOf(initNode);
                    parentNode = initNode;
                }
            }
            continue;
        }

        val listOfNewNodes: MutableList<Node> = mutableListOf();
        for (i in 0..<row.size) {
            if (row[i] == '^') {
                listOfNewNodes.add(Node(i));
            }
        }

        listOfLeafNodes.forEach {leafNode ->
            listOfNewNodes.forEach {newNode ->
                if (leafNode.getIndex() - 1 == newNode.getIndex() && leafNode.getLeftNode() == null) {
                    leafNode.setLeftNode(newNode);
                    newNode.selectNode();
                    newNode.incrementParents(leafNode.getNumParents())
                }
                if (leafNode.getIndex() + 1 == newNode.getIndex() && leafNode.getRightNode() == null) {
                    leafNode.setRightNode(newNode);
                    newNode.selectNode();
                    newNode.incrementParents(leafNode.getNumParents());
                }
            }
        }

        listOfLeafNodes.forEach {leafNode ->
            if (leafNode.getLeftNode() == null || leafNode.getRightNode() == null) {
                listOfNewNodes.add(leafNode);
            }
        }

        listOfNewNodes.forEach {newNode ->
            if (!listOfUsedNodes.contains(newNode) && newNode.isSelected()) {
                listOfUsedNodes.add(newNode);
            }
        }

        listOfLeafNodes = listOfNewNodes.ifEmpty { listOfLeafNodes };
    }
    var totalCount: Long = 0;
    listOfUsedNodes.forEach {usedNode ->
        var count = 0;
        if (usedNode.getLeftNode() == null) {
            count++;
        }
        if (usedNode.getRightNode() == null) {
            count++;
        }
        totalCount += usedNode.getNumParents() * count;
    }
    println(totalCount);
}

class Node(private val index: Int, private var leftNode: Node? = null, private var rightNode: Node? = null, private var parents: Long = 0) {
    private var visits = 0;
    private var selected = false;

    fun setLeftNode(node: Node) {
        leftNode = node;
    }

    fun setRightNode(node: Node) {
        rightNode = node;
    }

    fun getLeftNode(): Node? {
        return leftNode;
    }

    fun getRightNode(): Node? {
        return rightNode;
    }

    fun getIndex(): Int {
        return index;
    }

    fun visitNode() {
        visits++;
    }

    fun getVisits(): Int {
        return visits;
    }

    fun resetVisits() {
        visits = 0;
    }

    fun selectNode() {
        selected = true;
    }

    fun isSelected(): Boolean {
        return selected;
    }

    fun incrementParents(numNewParents: Long) {
        parents += numNewParents;
    }

    fun getNumParents(): Long {
        return parents;
    }
}

fun recursiveFunction(indexOfBeam: Int, row: Int, instructions: List<CharArray>): Long {
    if (row + 1 > instructions.size) {
        return 1;
    }
    var numBeams: Long = 0;
    if (instructions[row][indexOfBeam] == '^') {
        if (indexOfBeam - 1 > 0) {
            numBeams += recursiveFunction(indexOfBeam - 1, row + 1, instructions);
        }
        if (indexOfBeam + 1 < instructions[row].size) {
            numBeams += recursiveFunction(indexOfBeam + 1, row + 1, instructions);
        }
        return numBeams;
    } else {
        return recursiveFunction(indexOfBeam, row + 1, instructions);
    }
}

fun partTwoIterative() {
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day7\\input").inputStream();
    val instructions: MutableList<CharArray> = mutableListOf();
    rawFile.bufferedReader().forEachLine { line ->
        instructions.add(line.toCharArray());
    }

    var parentNode: Node = Node(index = instructions[0].indexOf('S'));
    val initIndex: Int = parentNode.getIndex();
    var listOfLeafNodes: List<Node> = listOf();

    for (row in instructions) {
        if (row.contains('S')) {
            continue;
        }

        if (listOfLeafNodes.isEmpty()) {
            for (i in 0..<row.size) {
                if (row[i] == '^' && i == initIndex) {
                    val initNode: Node = Node(i);
                    listOfLeafNodes = listOf(initNode);
                    parentNode = initNode;
                }
            }
            continue;
        }

        val listOfNewNodes: MutableList<Node> = mutableListOf();
        for (i in 0..<row.size) {
            if (row[i] == '^') {
                listOfNewNodes.add(Node(i));
            }
        }

        listOfLeafNodes.forEach {leafNode ->
            listOfNewNodes.forEach {newNode ->
                if (leafNode.getIndex() - 1 == newNode.getIndex() && leafNode.getLeftNode() == null) {
                    leafNode.setLeftNode(newNode);
                }
                if (leafNode.getIndex() + 1 == newNode.getIndex() && leafNode.getRightNode() == null) {
                    leafNode.setRightNode(newNode);
                }
            }
        }

        listOfLeafNodes.forEach {leafNode ->
            if (leafNode.getLeftNode() == null || leafNode.getRightNode() == null) {
                listOfNewNodes.add(leafNode);
            }
        }

        listOfLeafNodes = listOfNewNodes.ifEmpty { listOfLeafNodes };
    }

    val stack: Stack<Node> = Stack<Node>();
    stack.push(parentNode);
    var finalCount = 0;

    while (stack.isNotEmpty()) {
        if (stack.peek().getVisits() == 2) {
            stack.peek().resetVisits();
            stack.pop();
        } else if (stack.peek().getVisits() == 1) {
            stack.peek().visitNode();
            if (stack.peek().getRightNode() != null) {
                stack.push(stack.peek().getRightNode());
            } else {
                finalCount++;
            }
        } else {
            stack.peek().visitNode();
            if (stack.peek().getLeftNode() != null) {
                stack.push(stack.peek().getLeftNode());
            } else {
                finalCount++;
            }
        }
    }
    println(finalCount);
}

fun partTwoRecursive() {
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day7\\input").inputStream();
    val instructions: MutableList<CharArray> = mutableListOf();
    rawFile.bufferedReader().forEachLine { line ->
        instructions.add(line.toCharArray());
    }
    val indexOfBeam = instructions[0].indexOf('S');
    // Count the first, +1.
    println(recursiveFunction(indexOfBeam, 0, instructions) + 1);
}

fun partOne() {
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day7\\input").inputStream();
    val instructions: MutableList<CharArray> = mutableListOf();
    var currentBeams: MutableList<Int> = mutableListOf();
    rawFile.bufferedReader().forEachLine { line ->
        instructions.add(line.toCharArray());
    }

    var countOfSplits = 0;

    for (row in instructions) {
        if (currentBeams.isEmpty()) {
            for (i in 0..<row.size) {
                if (row[i] == 'S') {
                    currentBeams.add(i);
                }
            }
        } else {
            val nextBeams: MutableList<Int> = mutableListOf();
            for (beam in currentBeams) {
                if (row[beam] == '^') {
                    countOfSplits++;
                    if (beam - 1 >= 0 && !nextBeams.contains(beam - 1)) {
                        nextBeams.add(beam - 1);
                    }

                    if (beam + 1 < row.size && !nextBeams.contains(beam + 1)) {
                        nextBeams.add(beam + 1);
                    }
                } else {
                    if (!nextBeams.contains(beam)) {
                        nextBeams.add(beam);
                    }
                }
            }
            currentBeams = nextBeams;
        }
    }

    println(countOfSplits);
}