package Doors;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day3Part2 {
    public static void main(String[] args) throws IOException {

        final List<String> lines = Files.readAllLines(Path.of("data/day03Part2.txt"));

        final int rows = lines.size();
        final int cols = lines.get(0).length();

        boolean[][] tree = new boolean[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                tree[row][col] = lines.get(row).charAt(col) == '#';
            }
        }

        double squareCount = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                if (!tree[row][col]) {
                    continue;
                }

                for (int stepCol = 1; stepCol < cols; stepCol++) {
                    for (int stepRow = 0; stepRow < rows; stepRow++) {

                        int row2 = row + stepRow;
                        int col2 = col + stepCol;
                        int row3 = row2 + stepCol;
                        int col3 = col2 - stepRow;
                        int row4 = row + stepCol;
                        int col4 = col - stepRow;

                        if (row2 >= rows || col2 >= cols || row3 >= rows || col4 < 0) {
                            continue;
                        }

                        if (tree[row2][col2] && tree[row3][col3] && tree[row4][col4]) {
                            squareCount++;
                        }
                    }
                }
            }
        }
        System.out.printf("Lösung: %.0f%n", squareCount);
    }
}