import java.util.*;

class LabTest {
    public static void main(String[] args) throws Exception {
        check95();
        check96();
        check97();
        check98();
        check99();
        check100();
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

    static void check97() throws Exception {
        var r=Scenario.parse(java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/isolated.txt")));
        var rows=Lab.constraints(r);
        assert rows.subList(1,5).equals(List.of("0 ELIGIBLE 0","1 TOO_LARGE -1","2 TOO_LATE -1","3 CUT_OFF -1"));
        assert rows.contains("in every maximum [0]");
    }

    static void check98() throws Exception {
        var rows=Lab.stress(Scenario.parse(java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/channel.txt"))));
        assert rows.contains("Impact[tile=1, lost=2, extraTime=-7]");
        assert rows.stream().filter(s -> s.startsWith("Capacity")).count()==2;
    }

    static void check99() throws Exception {
        try (var in=java.nio.file.Files.newInputStream(java.nio.file.Path.of("examples/bridge.txt"))) {
            assert Lab.run(new String[]{"close","1","2"},in).equals(List.of(
                    "before 1 clock 2","remaining [1]","unchanged 2 finish 6","closed 1 finish 2"));
        }
    }

    static void check100() throws Exception {
        var r=Scenario.parse(java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/channel.txt")));
        assert Scenario.execute("plan",r).equals(java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/channel-expected.txt")));
        for (String mode : List.of("policy","explore","limits","stress")) {
            try (var in=java.nio.file.Files.newInputStream(java.nio.file.Path.of("examples/channel.txt"))) {
                assert !Lab.run(new String[]{mode},in).isEmpty();
            }
        }
    }
}
