class ProfileTest {
    public static void main(String[] args) throws Exception {
        for (String bad : new String[]{"1","00,0,1","1,2,0","1,2,3,4","101,0,1","0,0,1025"})
            BoardTest.bad(() -> Shoal.rules(bad));
        var r = Shoal.simulate(new String[]{"examples/spit.txt","11","-","1,2,1"});
        assert r.last().left() == 0 && r.last().safe() == 2;
        assert Shoal.rules("100,100,1024").equals(new Rules(100,100,1024));
    }
}
