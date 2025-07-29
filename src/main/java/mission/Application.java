package mission;

import api.Console;
import mission.model.Cuisine;
import mission.util.CuisineCsvReader;
import mission.view.OutputView;

import java.io.File;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            File file = new File("path/to/Cuisine.csv"); // CSV 파일 경로 지정
            CuisineCsvReader reader = new CuisineCsvReader();
            List<Cuisine> cuisines = reader.read(file);
            OutputView.printCuisines(cuisines);
        } catch (Exception e) {
            System.out.println("파일 읽기 실패: " + e.getMessage());
        }
    }
}