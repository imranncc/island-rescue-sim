class FaultGridTest {
    public static void main(String[] args) {
        Board b = new Board("C.?","?#.",".??");
        int count = 0;
        for (int seats : new int[]{1,2,8}) for (int price : new int[]{0,2})
            for (int budget = 2; budget <= 42; budget++) for (int mask = 0; mask < 64; mask++) {
                int bits = mask;
                Rules r = new Rules(price,2,seats);
                var t = Mission.run(b,budget,i -> i <= 6 && (bits & (1 << (i-1))) != 0,r);
                Ledger.check(b,budget,r,t);
                long attempts = t.events().stream().filter(e -> e.kind().equals("LOOK") || e.kind().equals("MISS")).count();
                assert attempts <= 2*b.size && t.last().safe() <= 4;
                if ((bits & 3) == 3 && budget >= 2+2*price) assert t.reason().equals("FAULT");
                count++;
            }
        assert count == 15744;
    }
}
