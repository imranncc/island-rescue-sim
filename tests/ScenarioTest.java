import java.util.*;

class ScenarioTest {
    public static void main(String[] args) throws Exception {
        check82();
        check83();
        check84();
        check85();
        check86();
        check87();
        check88();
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

    static void check84() throws Exception {
        var rows=List.of("COAST1 C2?/1?. 2 9","party 4 1 0 8","party 2 1 0 8","gate 5 4 0 2","gate 1 3 2 1");
        var canonical=Scenario.encode(Scenario.parse(rows));
        assert canonical.get(0).contains("/.?") && canonical.get(1).equals(rows.get(1));
        assert canonical.get(3).equals(rows.get(4)) && Scenario.encode(Scenario.parse(canonical)).equals(canonical);
    }

    static void check85() throws Exception {
        var r=Scenario.parse(java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/dilemma.txt")));
        assert Scenario.comparison(r).equals(java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/dilemma-expected.txt")));
    }

    static void check86() throws Exception {
        var r=Scenario.parse(java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/channel.txt")));
        assert Scenario.itinerary(r,new Planner(r).best()).equals(
                java.nio.file.Files.readAllLines(java.nio.file.Path.of("examples/channel-expected.txt")));
    }

    static void check87() throws Exception {
        var r=Scenario.read(new java.io.ByteArrayInputStream("COAST1 C 1 0\r\n".getBytes()));
        assert Scenario.execute("plan",r).equals(List.of("safe 0 finish 0"));
        BoardTest.bad(() -> Scenario.execute("run",r));
        try { Scenario.read(new java.io.ByteArrayInputStream(new byte[4097])); throw new AssertionError(); }
        catch (IllegalArgumentException expected) {}
    }

    static void check88() throws Exception {
        for (String data : List.of("","COAST1 C? 1 0\n","COAST1 C 1 2\nprivate-line","x".repeat(4097))) {
            var p = new ProcessBuilder(java.nio.file.Path.of(System.getProperty("java.home"),"bin","java").toString(),
                    "-cp",System.getProperty("java.class.path"),"Scenario","compare").start();
            try (var out=p.getOutputStream()) { out.write(data.getBytes()); }
            assert p.waitFor()==2 && p.getInputStream().readAllBytes().length==0;
            assert new String(p.getErrorStream().readAllBytes()).strip().equals("Check scenario format, limits and mode.");
        }
    }
}
