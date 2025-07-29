package mission.util;

import mission.model.Cuisine;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class CuisineCsvReader extends CsvReader<Cuisine> {
    @Override
    public List<Cuisine> read(File filePath) throws IOException {
        List<Cuisine> cuisines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                cuisines.add(new Cuisine(Integer.parseInt(values[0]), values[2]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return cuisines;
    }
}