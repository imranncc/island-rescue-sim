import java.util.*;
class BoardTest {
    static void bad(Runnable action) {
        try { action.run(); throw new AssertionError("accepted invalid input"); }
        catch (IllegalArgumentException expected) {}
    }
    public static void main(String[] args) {
        String[] rows = {"#C","?."};
        Board b = new Board(rows);
        rows[0] = "..";
        assert b.tile(1) == 'C' && b.neighbors(1).equals(List.of(3,0));
        bad(() -> new Board("C",".."));
        bad(() -> new Board("CC"));
        bad(() -> new Board("."));
        bad(() -> new Board("C~"));
        bad(() -> new Board("C" + ".".repeat(32)));
        assert new Board("C").neighbors(0).isEmpty();
    }
}
