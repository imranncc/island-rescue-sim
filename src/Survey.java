import java.util.*;

final class Survey {
    private final Board board;
    private final Set<Integer> known = new HashSet<>();
    private final Set<Integer> visited = new HashSet<>();

    Survey(Board board) {
        this.board = board;
        known.add(board.camp);
    }

    boolean observe(int p) {
        if (!known.contains(p)) throw new IllegalArgumentException("unknown tile");
        for (int q : board.neighbors(p))
            if (board.tile(q) != '#') known.add(q);
        return visited.add(p) && board.tile(p) == '?';
    }

    boolean open(int p) { return known.contains(p); }
    boolean frontier(int p) { return open(p) && !visited.contains(p); }
    int count() { return visited.size(); }
}
