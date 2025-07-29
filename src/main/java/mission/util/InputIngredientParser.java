package mission.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputIngredientParser {

    public static List<String> parse(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }
}
