import java.util.*;

class PlannerTest {
    public static void main(String[] args) throws Exception {
        check61();
    }

    static void check61() throws Exception {
        var p = new Planner(new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,2,0,7),new Relief.Party(2,1,0,7)),2,7));
        assert p.loads(0).equals(List.of(1,2)) && p.loads(1).equals(List.of(2));
        BoardTest.bad(() -> p.loads(4));
    }
}
