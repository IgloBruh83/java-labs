package Lab07.task_1_1;

import java.util.List;
import java.util.Objects;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class AbbrivationBuilder {

    public static String build(List<String> list) {
        StringBuilder result = new StringBuilder();
        list.stream()
                .filter(Objects::nonNull)
                .filter(word -> !word.isEmpty())
                .forEachOrdered(word -> result.append(word.charAt(0)));
        return result.toString();
    }
}
