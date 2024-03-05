import java.nio.file.*;
import java.util.*;
class TraceTest {
    static void reject(List<String> lines, int number) {
        try {
            Trace.verify(new Board("C??#?"),4,Rules.CLASSIC,"3,4",lines);
            throw new AssertionError();
        } catch (IllegalArgumentException ex) {
            assert ex.getMessage().equals("line "+number);
        }
    }
    public static void main(String[] args) throws Exception {
        Board board = new Board("C??#?");
        var lines = Files.readAllLines(Path.of("examples/interrupted.txt"));
        Trace.verify(board,4,Rules.CLASSIC,"3,4",lines);
        reject(lines.subList(0,10),11);
        var extra = new ArrayList<>(lines);
        extra.add("CLEAR");
        reject(extra,12);
        for (int i = 0; i < lines.size(); i++) {
            var altered = new ArrayList<>(lines);
            altered.set(i,lines.get(i)+" ");
            reject(altered,i+1);
        }
        BoardTest.bad(() -> Trace.verify(board,4,Rules.CLASSIC,"-",lines));
    }
}
