package mission.util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class CuisineCsvReader extends CsvReader<Map<String, Integer>> {

    @Override
    public Map<String, Integer> read(File ignored) throws IOException {
        Map<String, Integer> cuisines = new HashMap<>();

        InputStream is = getClass().getClassLoader().getResourceAsStream("Cuisine.csv");
        if (is == null) {
            throw new IOException("Cuisine.csv 파일을 찾을 수 없습니다.");
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 3) {
                    int cuisineId = Integer.parseInt(values[0].trim());
                    String cuisineName = values[2].trim();
                    cuisines.put(cuisineName, cuisineId);
                }
            }
        }

        return cuisines;
    }
}
