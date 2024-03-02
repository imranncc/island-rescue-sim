class MissionTest {
    public static void main(String[] args) {
        Board board = new Board("C??#?");
        var full = Mission.run(board,4,i -> false);
        assert full.reason().equals("CLEAR") && full.last().safe() == 2;
        assert full.last().left() == 0 && full.last().position() == 0;
        assert full.events().stream().limit(full.events().size()-1).allMatch(e -> e.safe() == 0);
        var partial = Mission.run(board,3,i -> false);
        assert partial.reason().equals("LIMIT") && partial.last().safe() == 1;
        assert partial.last().left() == 1;
        assert Mission.run(new Board("C"),0,i -> false).reason().equals("CLEAR");
        BoardTest.bad(() -> Mission.run(board,-1,i -> false));
        BoardTest.bad(() -> Mission.run(board,100001,i -> false));
        assert Mission.run(board,4,i -> true).surveyed() == 0;
    }
}
