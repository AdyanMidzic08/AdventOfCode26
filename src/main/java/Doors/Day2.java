package Doors;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {
    public static void main(String[] args) throws IOException {

        final String colorOrder = "roygbv";
        final int colorCount = colorOrder.length();

        final String puzzleInput = Files.readString(Path.of("data/day02.txt"));

        int currentColorIndex = 0;
        double totalDistance = 0;

        for (char instruction : puzzleInput.toCharArray()) {

            if (Character.isWhitespace(instruction)) {
                continue;
            }

            int targetColorIndex = colorOrder.indexOf(instruction);

            if (targetColorIndex == -1) {
                throw new IllegalArgumentException("Ungültige Farbe im Programm: '" + instruction + "'");
            }

            int distance = (targetColorIndex - currentColorIndex + colorCount) % colorCount;

            if (distance == 0) {
                distance = colorCount;
            }

            totalDistance += distance;
            currentColorIndex = targetColorIndex;
        }

        System.out.printf("Lösung: %.0f%n", totalDistance);
    }
}