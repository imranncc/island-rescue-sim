class RulesTest {
    public static void main(String[] args) {
        Rules r = new Rules(2,3,1);
        Board b = new Board("C?");
        Survey s = new Survey(b);
        s.observe(0);
        assert Choice.next(b,s,0,6,r).reason().equals("LIMIT");
        assert Choice.next(b,s,0,7,r).reason().equals("SEARCH");
        BoardTest.bad(() -> new Rules(-1,1,1));
        BoardTest.bad(() -> new Rules(0,101,1));
        BoardTest.bad(() -> new Rules(0,0,0));
        BoardTest.bad(() -> new Rules(0,0,1025));
    }
}
