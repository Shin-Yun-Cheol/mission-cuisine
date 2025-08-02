package mission.util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class RecipeCsvReader extends CsvReader<Map<Integer, Set<Integer>>> {

    @Override
    public Map<Integer, Set<Integer>> read(File ignored) throws IOException {
        Map<Integer, Set<Integer>> cuisineToIngredients = new HashMap<>();

        InputStream is = getClass().getClassLoader().getResourceAsStream("Recipe.csv");
        if (is == null) {
            throw new IOException("Recipe.csv 파일을 찾을 수 없습니다.");
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            br.readLine(); // 헤더 스킵

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 2) {
                    int cuisineId = Integer.parseInt(values[0].trim());
                    int ingredientId = Integer.parseInt(values[1].trim());

                    cuisineToIngredients
                            .computeIfAbsent(cuisineId, k -> new HashSet<>())
                            .add(ingredientId);
                }
            }
        }

        return cuisineToIngredients;
    }
}
