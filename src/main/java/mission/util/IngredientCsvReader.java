package mission.util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class IngredientCsvReader extends CsvReader<Map<String, Integer>> {

    @Override
    public Map<String, Integer> read(File ignored) throws IOException {
        Map<String, Integer> ingredients = new HashMap<>();

        // 클래스패스에서 리소스를 InputStream으로 가져오기
        InputStream is = getClass().getClassLoader().getResourceAsStream("Ingredient.csv");
        if (is == null) {
            throw new IOException("Ingredient.csv 파일을 찾을 수 없습니다.");
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 3) {
                    int ingredientId = Integer.parseInt(values[0].trim());
                    String ingredientName = values[1].trim();
                    ingredients.put(ingredientName, ingredientId);
                }
            }
        }

        return ingredients;
    }
}
