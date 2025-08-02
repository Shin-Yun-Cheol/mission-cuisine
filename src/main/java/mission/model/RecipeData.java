package mission.model;

import java.util.Map;
import java.util.Set;

public record RecipeData(
        Map<Integer, Set<Integer>> ingredientToCuisines,
        Map<Integer, Set<Integer>> cuisineToIngredients
) {}

