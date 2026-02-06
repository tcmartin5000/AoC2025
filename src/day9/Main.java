package day9;

import kotlin.Pair;

import java.io.*;
import java.util.*;
import java.util.stream.IntStream;

public class Main {
    static final int SIZE_X = 98241;
    static final int SIZE_Y = 98458;

    static final int MIN_Y = 0;

    public static void main(String[] args) throws IOException {
        File rawFile = new File("C:\\Users\\tcmar\\Documents\\aoc\\src\\day9\\input");
        List<Pair<Integer, Integer>> coords = new ArrayList<>();
        List<Long> listOfAreas = new ArrayList<Long>();

        try (BufferedReader reader = new BufferedReader(new FileReader(rawFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] lineSplit = line.split(",");
                coords.add(new Pair<>(Integer.valueOf(lineSplit[0]), Integer.valueOf(lineSplit[1])));
            }
        } catch (Exception e) {
            return;
        }

        boolean[][] floorCoords = new boolean[SIZE_X][SIZE_Y];

        for (int i = 0; i < coords.size(); i++) {
            Pair<Integer, Integer> coordI = coords.get(i);
            Pair<Integer, Integer> coordJ;
            if (i + 1 == coords.size()) {
                coordJ = coords.getFirst();
            } else {
                coordJ = coords.get(i + 1);
            }

            // If vertical gap, iterate over the vertical, else over the horizontal.
            if (coordI.getFirst().equals(coordJ.getFirst())) {
                int x = coordI.getFirst();
                int lowerY = (coordI.getSecond() > coordJ.getSecond()) ? coordJ.getSecond() : coordI.getSecond();
                int upperY = (coordI.getSecond() > coordJ.getSecond()) ? coordI.getSecond() : coordJ.getSecond();

                for (int y = lowerY; y <= upperY; y++) {
                    floorCoords[x][y] = true;
                }
            } else {
                int y = coordI.getSecond();
                int lowerX = (coordI.getFirst() > coordJ.getFirst()) ? coordJ.getFirst() : coordI.getFirst();
                int upperX = (coordI.getFirst() > coordJ.getFirst()) ? coordI.getFirst() : coordJ.getFirst();

                for (int x = lowerX; x <= upperX; x++) {
                    floorCoords[x][y] = true;
                }
            }
        }

        // Loop over rows and fill in the gaps.
        IntStream.range(MIN_Y, SIZE_Y).parallel().forEach((y) -> {
            int minX = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE;
            for (int x = 0; x < SIZE_X; x++) {
                if (floorCoords[x][y]) {
                    if (x < minX) {
                        minX = x;
                    }
                    if (x > maxX) {
                        maxX = x;
                    }
                }
            }
            int finalMinX = minX;
            int finalMaxX = maxX;
            IntStream.range(0, SIZE_X).parallel().forEach((x) -> {
                if (x > finalMinX && x < finalMaxX) {
                    floorCoords[x][y] = true;
                }
            });
        });

/*        for (int y = 0; y < SIZE_Y; y++) {
            for (int x = 0; x < SIZE_X; x++) {
                System.out.print(floorCoords[x][y] ? 'X' : '.');
            }
            System.out.println();
        }*/

        // Now actually figure it out.
        coords.parallelStream().forEach((coord) -> {
            int i = coords.indexOf(coord);
            for (int j = i + 1; j < coords.size(); j++) {
                boolean isInvalid = false;
                Pair<Integer, Integer> coordI = coords.get(i);
                Pair<Integer, Integer> coordJ = coords.get(j);

                int minX = (coordI.getFirst() > coordJ.getFirst()) ? coordJ.getFirst() : coordI.getFirst();
                int minY = (coordI.getSecond() > coordJ.getSecond()) ? coordJ.getSecond() : coordI.getSecond();
                int maxX = (coordI.getFirst() > coordJ.getFirst()) ? coordI.getFirst() : coordJ.getFirst();
                int maxY = (coordI.getSecond() > coordJ.getSecond()) ? coordI.getSecond() : coordJ.getSecond();

                for (int k = minY; k <= maxY; k++) {
                    if (!floorCoords[minX][k] || !floorCoords[maxX][k]) {
                        isInvalid = true;
                        break;
                    }
                }
                if (isInvalid) {
                    continue;
                }

                for (int k = minX; k <= maxX; k++) {
                    if (!floorCoords[k][minY] || !floorCoords[k][maxY]) {
                        isInvalid = true;
                        break;
                    }
                }

                if (!isInvalid) {
                    long xVal = (coordI.getFirst() > coordJ.getFirst()) ? (Long.valueOf(coordI.getFirst()) - Long.valueOf(coordJ.getFirst()) + 1) : (Long.valueOf(coordJ.getFirst()) - Long.valueOf(coordI.getFirst()) + 1);
                    long yVal = (coordI.getSecond() > coordJ.getSecond()) ? (Long.valueOf(coordI.getSecond()) - Long.valueOf(coordJ.getSecond()) + 1) : (Long.valueOf(coordJ.getSecond()) - Long.valueOf(coordI.getSecond()) + 1);
                    listOfAreas.add(xVal * yVal);
                }
            }
        });

        Collections.sort(listOfAreas, Collections.reverseOrder());

        System.out.println(listOfAreas.get(0));
    }
}
