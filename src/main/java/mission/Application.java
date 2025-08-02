package mission;

import mission.service.SuggestCuisines;
import mission.util.*;
import mission.controller.CuisineSuggester;
import mission.view.InputView;
import mission.view.OutputView;

import java.util.*;

public class Application {
    public static void main(String[] args) throws Exception {
        // CSV Reader 초기화
        IngredientCsvReader ingredientReader = new IngredientCsvReader();
        RecipeCsvReader recipeReader = new RecipeCsvReader();
        CuisineCsvReader cuisineReader = new CuisineCsvReader();

        // Map 데이터 로드
        Map<String, Integer> ingredientMap = ingredientReader.read(null);
        Map<Integer, Set<Integer>> recipeMap = recipeReader.read(null);
        Map<String, Integer> cuisineMap = cuisineReader.read(null);

        SuggestCuisines service = new SuggestCuisines(ingredientMap, recipeMap, cuisineMap);
        CuisineSuggester suggester = new CuisineSuggester(service);

        // 입력
        List<String> parsedIngredients = InputView.readIngredients();

        // 추천
        List<String> results = suggester.suggestCuisine(parsedIngredients);

        // 출력
        OutputView.printRecommendations(results);
    }
}
