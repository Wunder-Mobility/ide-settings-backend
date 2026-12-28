package co.gourban.example;

import java.util.List;
import java.util.function.BiFunction;

/**
 * Uses the Java 22+ unnamed variable `_` as a lambda parameter, a catch parameter and local
 * variables. goUrban_v3 accepts a lone `_` there, so this fixture must produce NO
 * [LambdaParameterName], [CatchParameterName] or [LocalVariableName] violation.
 */
public class GoodUnnamedVariables {

    int count(List<String> values) {
        int count = 0;
        for (var _ : values) {
            count++;
        }
        try {
            var _ = Integer.parseInt("1");
        } catch (NumberFormatException _) {
            count--;
        }
        BiFunction<String, String, Integer> first = (value, _) -> value.length();
        return count + first.apply("a", "b");
    }
}
