import java.util.*;
import java.util.function.IntPredicate;

final class Outages {
    static IntPredicate parse(String input) {
        if (input.equals("-")) return i -> false;
        if (input.length() > 319) throw new IllegalArgumentException("fault list");
        Set<Integer> attempts = new HashSet<>();
        for (String item : input.split(",",-1)) {
            if (!item.matches("[1-9][0-9]{0,3}") || attempts.size() == 64)
                throw new IllegalArgumentException("fault index");
            int index = Integer.parseInt(item);
            if (index > 2048 || !attempts.add(index)) throw new IllegalArgumentException("fault range or duplicate");
        }
        return attempts::contains;
    }
}
