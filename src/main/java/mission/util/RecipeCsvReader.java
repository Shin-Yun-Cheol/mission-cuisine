package mission.util;

import mission.model.Cuisine;
import mission.model.Recipe;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class RecipeCsvReader extends CsvReader<Recipe> {

    @Override
    public List<Recipe> read(File ignored) throws IOException {
        List<Recipe> Recipes = new ArrayList<>();

        // 클래스패스에서 리소스를 InputStream으로 가져오기
        InputStream is = getClass().getClassLoader().getResourceAsStream("Cuisine.csv");
        if (is == null) {
            throw new IOException("Cuisine.csv 파일을 찾을 수 없습니다.");
        }

        // 외부 라이브러리 없이 문자셋 명시
        BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));

        String line;
        br.readLine(); // skip header
        while ((line = br.readLine()) != null) {
            String[] values = line.split(",");
            if (values.length >= 3) {
                int cuisineId = Integer.parseInt(values[0]);
                int ingredientId = Integer.parseInt(values[2]);
                Recipes.add(new Recipe(cuisineId, ingredientId));
            }
        }

        br.close();
        return Recipes;
    }
}
