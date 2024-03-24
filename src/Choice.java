import java.util.*;

record Choice(String reason, List<Integer> steps) {
    static Choice next(Board board, Survey survey, int here, int left) {
        return next(board,survey,here,left,Rules.CLASSIC);
    }

    static Choice next(Board board, Survey survey, int here, int left, Rules rules) {
        return next(board,survey,here,left,rules,false);
    }

    static Choice next(Board board, Survey survey, int here, int left, Rules rules, boolean reverse) {
        Routes home = new Routes(board,survey,board.camp);
        Routes out = new Routes(board,survey,here,reverse);
        boolean pending = false;
        for (int q : out.order()) {
            if (!survey.frontier(q)) continue;
            pending = true;
            if (rules.permits(left,out.distance(q),home.distance(q)))
                return new Choice("SEARCH", out.path(q));
        }
        if (out.distance(board.camp) + rules.close() > left) throw new IllegalStateException("reserve");
        return new Choice(pending ? "LIMIT" : "CLEAR", out.path(board.camp));
    }
}
