class SurveyTest {
    public static void main(String[] args) {
        Board b = new Board("C?.",".##");
        Survey s = new Survey(b);
        assert !s.observe(0) && s.frontier(1) && !s.open(2);
        BoardTest.bad(() -> s.observe(2));
        assert s.observe(1) && !s.observe(1) && s.open(2) && !s.open(4);
        assert s.count() == 2 && !new Survey(b).open(1);
    }
}
