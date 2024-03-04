class FareTest {
    public static void main(String[] args) {
        Rules r = new Rules(2,3,5);
        Board b = new Board("C?");
        BoardTest.bad(() -> Mission.run(b,2,i -> false,r));
        assert Mission.run(b,3,i -> false,r).surveyed() == 0;
        assert Mission.run(b,8,i -> false,r).last().left() == 3;
        var exact = Mission.run(b,9,i -> false,r);
        assert exact.last().safe() == 1 && exact.last().left() == 0;
        var blocked = Mission.run(b,9,i -> i==2,r);
        assert blocked.reason().equals("LIMIT") && blocked.last().left() == 0;
        assert blocked.surveyed() == 1 && blocked.last().safe() == 0;
        assert Mission.run(b,11,i -> i==2,r).last().safe() == 1;
        assert Mission.run(b,11,i -> i>=2,r).reason().equals("FAULT");
    }
}
