import java.util.*;
import java.util.function.IntPredicate;

final class Mission {
    record Event(String kind, int position, int left, int aboard, int safe) {}
    record Result(String reason, int surveyed, List<Event> events) {
        Result { events = List.copyOf(events); }
        Event last() { return events.get(events.size() - 1); }
    }

    private final Board board;
    private final Rules rules;
    private final Survey survey;
    private final List<Event> events = new ArrayList<>();
    private int position, left, aboard, safe;

    private Mission(Board board, int budget, Rules rules) {
        this.rules = rules;
        if (budget < rules.close()) throw new IllegalArgumentException("closing reserve");
        if (budget < 0 || budget > 100000) throw new IllegalArgumentException("budget");
        this.board = board;
        position = board.camp;
        left = budget;
        survey = new Survey(board);
    }

    static Result run(Board board, int budget, IntPredicate missing) {
        return run(board,budget,missing,Rules.CLASSIC);
    }

    static Result run(Board board, int budget, IntPredicate missing, Rules rules) {
        return explore(board,budget,missing,rules,false);
    }

    static Result explore(Board board, int budget, IntPredicate missing, Rules rules, boolean reverse) {
        return new Mission(board,budget,rules).search(missing,reverse);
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
        left -= rules.close();
        if (left < 0) throw new IllegalStateException("closing reserve");
        safe += aboard;
        aboard = 0;
        log(reason);
        return new Result(reason,survey.count(),List.copyOf(events));
    }

    private Result search(IntPredicate missing, boolean reverse) {
        int attempt = 0;
        while (true) {
            var home = new Routes(board,survey,position).path(board.camp);
            for (int tries = 1; tries <= 2; tries++) {
                if (!rules.permits(left,0,home.size())) return finish("LIMIT",home);
                left -= rules.look();
                if (!missing.test(++attempt)) break;
                log("MISS");
                if (tries == 2) return finish("FAULT",home);
            }
            if (survey.observe(position)) aboard++;
            log("LOOK");
            if (aboard == rules.seats()) {
                walk(home);
                safe += aboard;
                aboard = 0;
                log("DROP");
            }
            Choice choice = Choice.next(board,survey,position,left,rules,reverse);
            if (!choice.reason().equals("SEARCH")) return finish(choice.reason(),choice.steps());
            walk(choice.steps());
        }
    }
}
