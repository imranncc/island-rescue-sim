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

    int duration(List<Integer> walk) {
        if (walk.isEmpty()) throw new IllegalArgumentException("start");
        int p = walk.get(0), total = 0;
        entry(p);
        for (int i=1; i<walk.size(); i++) {
            int next = walk.get(i);
            if (!board.neighbors(p).contains(next)) throw new IllegalArgumentException("edge");
            total = Math.addExact(total,entry(next));
            p = next;
        }
        return total;
    }

    record Visit(int tile, int time) {}
    static final Comparator<Visit> EARLY = Comparator.comparingInt(Visit::time).thenComparingInt(Visit::tile);

    int[] costs(int origin) { return costs(origin,false); }

    int[] homeTimes() { return costs(board.camp,true); }

    private int[] costs(int origin, boolean reverse) {
        entry(origin);
        int[] d = new int[board.size];
        Arrays.fill(d,Integer.MAX_VALUE);
        var queue = new PriorityQueue<>(EARLY);
        d[origin]=0;
        queue.add(new Visit(origin,0));
        while (!queue.isEmpty()) {
            var v = queue.remove();
            if (v.time != d[v.tile]) continue;
            for (int q : board.neighbors(v.tile)) {
                if (cost[q]==0) continue;
                int t = v.time + cost[reverse ? v.tile : q];
                if (t < d[q]) {
                    d[q]=t;
                    queue.add(new Visit(q,t));
                }
            }
        }
        return d;
    }

    List<Integer> returnWalk(int p) {
        entry(p);
        int[] back = homeTimes();
        if (back[p] == Integer.MAX_VALUE) return List.of();
        var walk = new ArrayList<Integer>();
        walk.add(p);
        while (p != board.camp) {
            int before = back[p];
            p = board.neighbors(p).stream().filter(q -> cost[q]>0 && back[q]==before-cost[q])
                    .findFirst().orElseThrow();
            walk.add(p);
        }
        return List.copyOf(walk);
    }

    record Reach(int tile, int minimum) {}

    List<Reach> roundTrips(int limit) {
        if (limit < 0) throw new IllegalArgumentException("limit");
        int[] out = costs(board.camp), back = homeTimes();
        var result = new ArrayList<Reach>();
        for (int p=0;p<board.size;p++)
            if (board.tile(p)=='?' && out[p]!=Integer.MAX_VALUE && out[p]+back[p]<=limit)
                result.add(new Reach(p,out[p]+back[p]));
        return List.copyOf(result);
    }
}
