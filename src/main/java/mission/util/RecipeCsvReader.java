package mission.util;

import mission.model.Recipe;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class RecipeCsvReader extends CsvReader<Recipe> {
    @Override
    public List<Recipe> read(File filePath) throws IOException {
        List<Recipe> cuisines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                cuisines.add(new Recipe(Integer.parseInt(values[0]), Integer.parseInt(values[1])));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return cuisines;
    }
}