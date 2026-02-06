package day8

import java.io.File

data class Point(val x: Long, val y: Long, val z: Long);
data class Distance(val pointA: Point, val pointB: Point, val distance: Long);

fun main(args: Array<String>) {
    partOne();
    partTwo();
}

fun partOne() {
    val distances: MutableList<Distance> = mutableListOf();
    val points: MutableList<Point> = mutableListOf();
    val circuits: MutableList<MutableList<Point>> = mutableListOf();
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day8\\input").inputStream();
    rawFile.bufferedReader().forEachLine { line ->
        val coordString: List<String> = line.split(',');
        val coordArray: LongArray = LongArray(3);
        for (i in 0..2) {
            coordArray[i] = coordString[i].toLong();
        }
        points.add(Point(coordArray[0], coordArray[1], coordArray[2]));
    }

    for (i in 0..<points.size) {
        for (j in i + 1..<points.size) {
            val distance: Long =
                (((points[j].x - points[i].x) * (points[j].x - points[i].x)) + ((points[j].y - points[i].y) * (points[j].y - points[i].y)) + ((points[j].z - points[i].z) * (points[j].z - points[i].z)));
            distances.add(Distance(points[i], points[j], distance));
        }
    }

    distances.sortBy { it.distance };

    for (i in 0..<1000) {
        var doNotAdd: Boolean = false;
        var containingCircuitIndices: MutableList<Int> = mutableListOf();
        for (j in 0..<circuits.size) {
            if (circuits[j].contains(distances[i].pointA) && circuits[j].contains(distances[i].pointB)) {
                doNotAdd = true;
                break;
            } else if (circuits[j].contains(distances[i].pointA) || circuits[j].contains(distances[i].pointB)) {
                containingCircuitIndices.add(j);
                continue;
            }
        }
        if (containingCircuitIndices.isEmpty()) {
            if (doNotAdd) {
                doNotAdd = false;
                continue;
            }
            circuits.add(mutableListOf(distances[i].pointA, distances[i].pointB));
        } else if (containingCircuitIndices.size == 1) {
            if (circuits[containingCircuitIndices[0]].contains(distances[i].pointA)) {
                circuits[containingCircuitIndices[0]].add(distances[i].pointB);
            } else {
                circuits[containingCircuitIndices[0]].add(distances[i].pointA);
            }
        } else {
            val listOne = circuits[containingCircuitIndices[0]];
            val listTwo = circuits[containingCircuitIndices[1]];

            circuits.remove(listOne);
            circuits.remove(listTwo);
            circuits.add((listOne + listTwo) as MutableList<Point>);
        }
    }

    println("Number circuits: ${circuits.size}");
    circuits.sortByDescending{it.size};
    println("Three largest multiplied: ${circuits[0].size * circuits[1].size * circuits[2].size}");
}

fun partTwo() {
    val distances: MutableList<Distance> = mutableListOf();
    val points: MutableList<Point> = mutableListOf();
    val circuits: MutableList<MutableList<Point>> = mutableListOf();
    val rawFile = File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day8\\input").inputStream();
    rawFile.bufferedReader().forEachLine { line ->
        val coordString: List<String> = line.split(',');
        val coordArray: LongArray = LongArray(3);
        for (i in 0..2) {
            coordArray[i] = coordString[i].toLong();
        }
        points.add(Point(coordArray[0], coordArray[1], coordArray[2]));
    }

    for (i in 0..<points.size) {
        for (j in i + 1..<points.size) {
            val distance: Long =
                (((points[j].x - points[i].x) * (points[j].x - points[i].x)) + ((points[j].y - points[i].y) * (points[j].y - points[i].y)) + ((points[j].z - points[i].z) * (points[j].z - points[i].z)));
            distances.add(Distance(points[i], points[j], distance));
        }
    }

    distances.sortBy { it.distance };
    var i = -1;
    var lastDistance: Distance = distances[0];
    while (points.isNotEmpty() || circuits.size > 1) {
        i++;
        var doNotAdd: Boolean = false;
        var containingCircuitIndices: MutableList<Int> = mutableListOf();
        for (j in 0..<circuits.size) {
            if (circuits[j].contains(distances[i].pointA) && circuits[j].contains(distances[i].pointB)) {
                doNotAdd = true;
                break;
            } else if (circuits[j].contains(distances[i].pointA) || circuits[j].contains(distances[i].pointB)) {
                containingCircuitIndices.add(j);
                continue;
            }
        }
        if (containingCircuitIndices.isEmpty()) {
            if (doNotAdd) {
                doNotAdd = false;
                continue;
            }
            circuits.add(mutableListOf(distances[i].pointA, distances[i].pointB));
            points.remove(distances[i].pointA);
            points.remove(distances[i].pointB);
            lastDistance = distances[i];
        } else if (containingCircuitIndices.size == 1) {
            if (circuits[containingCircuitIndices[0]].contains(distances[i].pointA)) {
                circuits[containingCircuitIndices[0]].add(distances[i].pointB);
                points.remove(distances[i].pointB);
                lastDistance = distances[i];
            } else {
                circuits[containingCircuitIndices[0]].add(distances[i].pointA);
                points.remove(distances[i].pointA);
                lastDistance = distances[i];
            }
        } else {
            val listOne = circuits[containingCircuitIndices[0]];
            val listTwo = circuits[containingCircuitIndices[1]];

            circuits.remove(listOne);
            circuits.remove(listTwo);
            circuits.add((listOne + listTwo) as MutableList<Point>);
            lastDistance = distances[i];
        }
    }

    println("Multiplied X: ${lastDistance.pointA.x * lastDistance.pointB.x}")
}