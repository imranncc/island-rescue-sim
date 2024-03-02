import java.util.*;
import java.util.function.IntPredicate;

final class Mission {
    record Event(String kind, int position, int left, int aboard, int safe) {}
    record Result(String reason, int surveyed, List<Event> events) {
        Event last() { return events.get(events.size() - 1); }
    }

    private final Board board;
    private final Survey survey;
    private final List<Event> events = new ArrayList<>();
    private int position, left, aboard, safe;

    private Mission(Board board, int budget) {
        if (budget < 0 || budget > 100000) throw new IllegalArgumentException("budget");
        this.board = board;
        position = board.camp;
        left = budget;
        survey = new Survey(board);
    }

    static Result run(Board board, int budget, IntPredicate missing) {
        return new Mission(board,budget).search(missing);
    }

    private void log(String kind) {
        events.add(new Event(kind,position,left,aboard,safe));
    }

    private void walk(List<Integer> route) {
        for (int next : route) {
            if (left == 0 || !survey.open(next) || !board.neighbors(position).contains(next))
                throw new IllegalStateException("invalid transition");
            left--;
            position = next;
            log("MOVE");
        }
    }

    private Result finish(String reason, List<Integer> back) {
        walk(back);
        if (position != board.camp) throw new IllegalStateException("away from camp");
        safe = aboard;
        aboard = 0;
        log(reason);
        return new Result(reason,survey.count(),List.copyOf(events));
    }

    private Result search(IntPredicate missing) {
        int attempt = 0;
        while (true) {
            if (missing.test(++attempt)) {
                log("MISS");
                if (missing.test(++attempt)) {
                    log("MISS");
                    return finish("FAULT",new Routes(board,survey,position).path(board.camp));
                }
            }
            if (survey.observe(position)) aboard++;
            log("LOOK");
            Choice choice = Choice.next(board,survey,position,left);
            if (!choice.reason().equals("SEARCH")) return finish(choice.reason(),choice.steps());
            walk(choice.steps());
        }
    }
}
