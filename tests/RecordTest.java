import java.util.*;

class RecordTest {
    public static void main(String[] args) throws Exception {
        check33();
    }

    static void check33() throws Exception {
        assert TripFile.event("MOVE 1023 0 0 1").position() == 1023;
        for (String s : List.of("MOVE 1024 0 0 1","MOVE  1 0 0 1","MOVE 1 +1 0 1","GO 1 0 0 0","MOVE 1 01 0 0"))
            BoardTest.bad(() -> TripFile.event(s));
    }
}
