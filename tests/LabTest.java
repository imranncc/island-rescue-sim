import java.util.*;

class LabTest {
    public static void main(String[] args) throws Exception {
        check95();
    }

    static void check95() throws Exception {
        var rows=Lab.policy();
        assert rows.subList(4,7).equals(java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/first-loss.txt")));
        assert Study.paired(List.of(Scenario.parse(rows.subList(4,7)))).largestLoss()==1;
    }
}
