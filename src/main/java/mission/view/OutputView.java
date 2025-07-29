package mission.view;

import mission.model.Cuisine;

import java.util.List;

public class OutputView {
    public static void printCuisines(List<Cuisine> cuisines) {
        System.out.println("📋 추출된 요리 목록:");

        for (Cuisine cuisine : cuisines) {
            System.out.printf("ID: %-3d | 이름: %s%n", cuisine.getId(), cuisine.getName());
        }
    }
}
