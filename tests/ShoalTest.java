class ShoalTest {
    public static void main(String[] args) throws Exception {
        var cove = Shoal.simulate(new String[]{"examples/cove.txt","8"});
        assert cove.last().safe() == 1 && cove.surveyed() == 5;
        assert Shoal.simulate(new String[]{"examples/lagoon.txt","40"}).surveyed() == 9;
        assert Shoal.simulate(new String[]{"examples/spit.txt","4","3,4"}).reason().equals("FAULT");
        for (String budget : new String[]{"-1","00","100001"}) {
            try { Shoal.simulate(new String[]{"examples/cove.txt",budget}); throw new AssertionError(); }
            catch (IllegalArgumentException expected) {}
        }
    }
}
