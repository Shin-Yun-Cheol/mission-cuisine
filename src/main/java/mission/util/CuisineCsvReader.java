package mission.util;

import mission.model.Cuisine;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CuisineCsvReader extends CsvReader<Cuisine> {

    @Override
    public List<Cuisine> read(File ignored) throws IOException {
        List<Cuisine> cuisines = new ArrayList<>();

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
                int id = Integer.parseInt(values[0]);
                String name = values[2];
                cuisines.add(new Cuisine(id, name));
            }
        }

        br.close();
        return cuisines;
    }
}
