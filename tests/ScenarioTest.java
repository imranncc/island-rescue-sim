import java.util.*;

class ScenarioTest {
    public static void main(String[] args) throws Exception {
        check82();
    }

    static void check82() throws Exception {
        assert Scenario.header("COAST1 C2/?. 3 20").coast().entry(1)==2;
        for (String h : List.of("COAST2 C 1 9","COAST1 C 0 0","COAST1 C"+".".repeat(12)+("/"+".".repeat(13)).repeat(4)+" 2 9"))
            BoardTest.bad(() -> Scenario.header(h));
    }
}
