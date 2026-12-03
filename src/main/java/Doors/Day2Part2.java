package Doors;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2Part2 {
    public static void main(String[] args) throws IOException {

        final String colorOrder = "roygbv";
        final int colorCount = colorOrder.length();

        final String puzzleInput = Files.readString(Path.of("data/day02Part2.txt"));

        int[] remaining = new int[colorCount];
        int totalInstructions = 0;

        for (char instruction : puzzleInput.toCharArray()) {

            if (Character.isWhitespace(instruction)) {
                continue;
            }

            int colorIndex = colorOrder.indexOf(instruction);

            if (colorIndex == -1) {
                throw new IllegalArgumentException("Ungültige Farbe im Programm: '" + instruction + "'");
            }

            remaining[colorIndex]++;
            totalInstructions++;
        }

        int currentColorIndex = 0;
        double totalDistance = 0;

        for (int step = 0; step < totalInstructions; step++) {

            for (int distance = colorCount; distance >= 1; distance--) {

                int targetColorIndex = (currentColorIndex + distance) % colorCount;

                if (remaining[targetColorIndex] > 0) {
                    remaining[targetColorIndex]--;
                    totalDistance += distance;
                    currentColorIndex = targetColorIndex;
                    break;
                }
            }
        }

        System.out.printf("Lösung: %.0f%n", totalDistance);
    }
}