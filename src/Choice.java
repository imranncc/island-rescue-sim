import java.util.*;

record Choice(String reason, List<Integer> steps) {
    static Choice next(Board board, Survey survey, int here, int left) {
        Routes home = new Routes(board,survey,board.camp);
        Routes out = new Routes(board,survey,here);
        boolean pending = false;
        for (int q : out.order()) {
            if (!survey.frontier(q)) continue;
            pending = true;
            if (out.distance(q) + home.distance(q) <= left)
                return new Choice("SEARCH", out.path(q));
        }
        if (out.distance(board.camp) > left) throw new IllegalStateException("reserve");
        return new Choice(pending ? "LIMIT" : "CLEAR", out.path(board.camp));
    }
}
