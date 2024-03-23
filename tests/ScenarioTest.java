import java.util.*;

class ScenarioTest {
    public static void main(String[] args) throws Exception {
        check82();
        check83();
    }

    static void check82() throws Exception {
        assert Scenario.header("COAST1 C2/?. 3 20").coast().entry(1)==2;
        for (String h : List.of("COAST2 C 1 9","COAST1 C 0 0","COAST1 C"+".".repeat(12)+("/"+".".repeat(13)).repeat(4)+" 2 9"))
            BoardTest.bad(() -> Scenario.header(h));
    }

    static void check83() throws Exception {
        var lines=List.of("COAST1 C? 2 7","party 1 2 1 7","gate 1 3 1 1");
        assert Scenario.parse(lines).pack().safe()==2;
        BoardTest.bad(() -> Scenario.parse(List.of(lines.get(0))));
        BoardTest.bad(() -> Scenario.parse(List.of(lines.get(0),lines.get(1),lines.get(2),lines.get(2))));
        BoardTest.bad(() -> Scenario.parse(List.of("COAST1 C 1 0","boat 0 1 0 1")));
    }
}
