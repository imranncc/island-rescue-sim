import java.util.*;

// Full information, free looks, unlimited seats. Only a comparison bound.
final class Hindsight {
    private record State(int tile, int rescued) {}

    static int best(Board board, int moves) {
        if (board.size > 12 || moves < 0 || moves > 24) throw new IllegalArgumentException("bound");
        Set<State> seen = new HashSet<>();
        var queue = new ArrayDeque<State>();
        State first = new State(board.camp,0);
        queue.add(first);
        seen.add(first);
        int best = 0;
        for (int depth = 0; depth <= moves && !queue.isEmpty(); depth++) {
            for (int n = queue.size(); n > 0; n--) {
                State state = queue.remove();
                if (state.tile == board.camp) best = Math.max(best,Integer.bitCount(state.rescued));
                if (depth == moves) continue;
                for (int p : board.neighbors(state.tile)) {
                    if (board.tile(p) == '#') continue;
                    int mask = state.rescued | (board.tile(p) == '?' ? 1 << p : 0);
                    var next = new State(p,mask);
                    if (seen.add(next)) queue.add(next);
                }
            }
        }
        return best;
    }

    public static void main(String[] args) {
        Board b = new Board("?C.");
        for (int moves = 0; moves <= 4; moves++)
            System.out.println(moves+" "+Mission.run(b,moves,i -> false).last().safe()+" "+best(b,moves));
    }
}
