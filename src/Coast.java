import java.util.*;

final class Coast {
    final Board board;
    private final int[] cost;

    Coast(String... rows) {
        board = new Board(Arrays.stream(rows).map(s -> s.replaceAll("[1-9]",".")).toArray(String[]::new));
        cost = new int[board.size];
        for (int p = 0; p < board.size; p++) {
            char ch = rows[p / board.width].charAt(p % board.width);
            cost[p] = ch == '#' ? 0 : ch >= '1' && ch <= '9' ? ch-'0' : 1;
        }
    }

    int entry(int p) {
        if (p < 0 || p >= board.size || cost[p] == 0) throw new IllegalArgumentException("land");
        return cost[p];
    }
}
