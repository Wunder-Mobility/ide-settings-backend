package co.gourban.example;

import java.util.List;
import java.util.function.Function;

/**
 * Names that only start with or consist of underscores are not the unnamed variable, so
 * goUrban_v3 MUST report a [LambdaParameterName], a [CatchParameterName] and a
 * [LocalVariableName] violation here.
 */
public class BadUnnamedVariables {

    int count(List<String> values) {
        int count = 0;
        for (var __ : values) {
            count++;
        }
        try {
            count += Integer.parseInt("1");
        } catch (NumberFormatException _e) {
            count--;
        }
        Function<String, Integer> length = _value -> _value.length();
        return count + length.apply("a");
    }
}
