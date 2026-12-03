package Doors;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.io.IOException;

public class Day1 {
    public static void main(String[] args) throws IOException {
        Map<Long, Integer> counts = new HashMap<>();

        for (String line : Files.readAllLines(Path.of("data/day01.txt"))) {
            if (line.isBlank()) continue;
            long id = Long.parseLong(line.trim());
            counts.put(id, counts.getOrDefault(id, 0) + 1);
        }

        System.out.println("Teil 1: " + productOfTop3(new HashMap<>(counts), false));
        System.out.println("Teil 2: " + productOfTop3(new HashMap<>(counts), true));
    }

    // fewest = true: die 3 seltensten IDs, sonst die 3 häufigsten
    static long productOfTop3(Map<Long, Integer> counts, boolean fewest) {
        long result = 1;
        for (int i = 0; i < 3; i++) {
            long bestId = 0;
            int bestCount = fewest ? Integer.MAX_VALUE : 0;
            for (long id : counts.keySet()) {
                int c = counts.get(id);
                if (fewest ? c < bestCount : c > bestCount) {
                    bestCount = c;
                    bestId = id;
                }
            }
            result *= bestId;
            counts.remove(bestId);
        }
        return result;
    }
}
