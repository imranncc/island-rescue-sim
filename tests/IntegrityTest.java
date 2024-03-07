import java.util.*;

class IntegrityTest {
    public static void main(String[] args) throws Exception {
        check26();
        check27();
        check28();
    }

    static void check26() throws Exception {
        var events = new ArrayList<Mission.Event>();
        events.add(new Mission.Event("CLEAR",0,0,0,0));
        var trip = new Mission.Result("CLEAR",0,events);
        events.clear();
        assert trip.events().size() == 1;
        try { trip.events().clear(); throw new AssertionError(); }
        catch (UnsupportedOperationException expected) {}
    }

    static void check27() throws Exception {
        Board b = new Board("C");
        Ledger.check(b,100000,Rules.CLASSIC,Mission.run(b,100000,i -> false));
        var log = List.of(new Mission.Event("LOOK",0,100001,0,0),new Mission.Event("CLEAR",0,100001,0,0));
        BoardTest.bad(() -> Ledger.check(b,100001,Rules.CLASSIC,new Mission.Result("CLEAR",1,log)));
    }

    static void check28() throws Exception {
        Board b = new Board("C?");
        var t = Mission.run(b,2,i -> i==2);
        var log = new ArrayList<>(t.events());
        log.remove(3);
        log.set(4,new Mission.Event("LIMIT",0,0,0,0));
        BoardTest.bad(() -> Ledger.check(b,2,Rules.CLASSIC,new Mission.Result("LIMIT",1,log)));
        Ledger.check(b,2,Rules.CLASSIC,t);
    }
}
