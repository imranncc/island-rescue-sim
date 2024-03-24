import java.util.*;

final class Routes {
    private final Map<Integer,Integer> parent = new LinkedHashMap<>();
    private final Map<Integer,Integer> distance = new HashMap<>();

    Routes(Board board, Survey survey, int start) {
        this(board,survey,start,false);
    }

    Routes(Board board, Survey survey, int start, boolean reverse) {
        if (!survey.open(start)) throw new IllegalArgumentException("start");
        var queue = new ArrayDeque<Integer>();
        parent.put(start, start);
        distance.put(start, 0);
        queue.add(start);
        while (!queue.isEmpty()) {
            int p = queue.remove();
            var neighbors = board.neighbors(p);
            if (reverse) Collections.reverse(neighbors);
            for (int q : neighbors) {
                if (!survey.open(q) || parent.containsKey(q)) continue;
                parent.put(q, p);
                distance.put(q, distance.get(p) + 1);
                queue.add(q);
            }
        }
    }

    Set<Integer> order() { return Collections.unmodifiableSet(parent.keySet()); }
    int distance(int p) { return distance.get(p); }
    List<Integer> path(int p) {
        if (!parent.containsKey(p)) throw new IllegalArgumentException("no route");
        var steps = new ArrayDeque<Integer>();
        while (parent.get(p) != p) {
            steps.addFirst(p);
            p = parent.get(p);
        }
        return List.copyOf(steps);
    }
}
