import java.nio.file.*;
import java.io.*;
class WorkshopTest {
    public static void main(String[] args) throws Exception {
        var bytes = new ByteArrayOutputStream();
        var previous = System.out;
        try {
            System.setOut(new PrintStream(bytes));
            Sweep.main(new String[]{"C??","1,2,1","12"});
            System.out.println("moves greedy informed");
            Hindsight.main(new String[0]);
        } finally {
            System.setOut(previous);
        }
        assert bytes.toString().lines().toList().equals(Files.readAllLines(Path.of("examples/thresholds.txt")));
        var b = new Board(Islands.scatter(7,5,25,14));
        var rules = new Rules(1,2,3);
        var trip = Mission.run(b,30,Outages.parse("2"),rules);
        Ledger.check(b,30,rules,trip);
        Trace.verify(b,30,rules,"2",Trace.lines(trip));
    }
}
