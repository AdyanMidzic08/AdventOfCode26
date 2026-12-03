package Doors;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day3 {
    public static void main(String[] args) throws IOException {

        final List<String> lines = Files.readAllLines(Path.of("data/day03.txt"));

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

                for (int size = 1; row + size < rows && col + size < cols; size++) {

                    if (tree[row][col + size] && tree[row + size][col] && tree[row + size][col + size]) {
                        squareCount++;
                    }
                }
            }
        }

        System.out.printf("Lösung: %.0f%n", squareCount);
    }
}