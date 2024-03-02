class OutagesTest {
    public static void main(String[] args) {
        Board b = new Board("C??");
        var retry = Mission.run(b,4,Outages.parse("2"));
        assert retry.last().safe() == 2 && retry.last().left() == 0;
        var abort = Mission.run(b,4,Outages.parse("3,4"));
        assert abort.reason().equals("FAULT") && abort.last().safe() == 1;
        assert abort.last().position() == 0 && abort.surveyed() == 2;
        assert abort.events().stream().filter(e -> e.kind().equals("MISS")).count() == 2;
        for (String bad : new String[]{"", "0","1,1","2,","2049"," 1"})
            BoardTest.bad(() -> Outages.parse(bad));
    }
}
