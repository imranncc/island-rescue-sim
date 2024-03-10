import java.util.*;

class RecordTest {
    public static void main(String[] args) throws Exception {
        check33();
        check34();
        check35();
    }

    static void check33() throws Exception {
        assert TripFile.event("MOVE 1023 0 0 1").position() == 1023;
        for (String s : List.of("MOVE 1024 0 0 1","MOVE  1 0 0 1","MOVE 1 +1 0 1","GO 1 0 0 0","MOVE 1 01 0 0"))
            BoardTest.bad(() -> TripFile.event(s));
    }

    static void check34() throws Exception {
        var lines = java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/interrupted.txt"));
        assert Trace.lines(TripFile.decode(lines)).equals(lines);
        var twice = new ArrayList<>(lines);
        twice.add(10,lines.get(9));
        BoardTest.bad(() -> TripFile.decode(twice));
        BoardTest.bad(() -> TripFile.decode(lines.subList(0,10)));
    }

    static void check35() throws Exception {
        String s = "SHOAL1 C?/.# 7 3,4 1,2,1";
        assert TripFile.ticket(s).header().equals(s);
        BoardTest.bad(() -> TripFile.ticket(s.replace("SHOAL1","SHOAL2")));
        BoardTest.bad(() -> TripFile.ticket(s.replace(" 7 "," 1 ")));
    }
}
