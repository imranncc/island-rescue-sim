class ShuttleTest {
    public static void main(String[] args) {
        Board b = new Board("C??");
        Rules one = new Rules(1,2,1);
        var full = Mission.run(b,11,i -> false,one);
        assert full.last().safe() == 2 && full.last().left() == 0;
        assert full.events().stream().filter(e -> e.kind().equals("DROP")).count() == 2;
        assert full.events().stream().allMatch(e -> e.aboard() <= 1);
        assert full.surveyed() == 3;
        var shortTrip = Mission.run(b,10,i -> false,one);
        assert shortTrip.last().safe() == 1 && shortTrip.reason().equals("LIMIT");
        var fault = Mission.run(b,12,i -> i>=3,one);
        assert fault.reason().equals("FAULT") && fault.last().safe() == 1;
        assert Mission.run(b,9,i -> false,new Rules(1,2,2)).last().safe() == 2;
    }
}
