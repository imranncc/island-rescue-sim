import java.util.*;

class LabTest {
    public static void main(String[] args) throws Exception {
        check95();
        check96();
    }

    static void check95() throws Exception {
        var rows=Lab.policy();
        assert rows.subList(4,7).equals(java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/first-loss.txt")));
        assert Study.paired(List.of(Scenario.parse(rows.subList(4,7)))).largestLoss()==1;
    }

    static void check96() throws Exception {
        var rows=Lab.explore();
        assert rows.size()==11 && rows.get(2).equals("0 0 81") && rows.get(10).equals("8 0 81");
        System.out.println(rows);
    }
}
