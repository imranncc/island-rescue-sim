import java.util.*;

class IntegrityTest {
    public static void main(String[] args) throws Exception {
        check26();
        check27();
        check28();
        check29();
        check30();
        check31();
        check32();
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

    static void check29() throws Exception {
        Board b = new Board("C?.");
        Rules r = new Rules(0,0,1);
        var t = Mission.run(b,4,i -> false,r);
        var log = new ArrayList<>(t.events());
        log.set(3,new Mission.Event("MOVE",2,2,1,0));
        log.add(4,new Mission.Event("MOVE",1,1,1,0));
        log.add(5,new Mission.Event("MOVE",0,0,1,0));
        log.set(6,new Mission.Event("DROP",0,0,0,1));
        log.set(7,new Mission.Event("LIMIT",0,0,0,1));
        BoardTest.bad(() -> Ledger.check(b,4,r,new Mission.Result("LIMIT",2,log)));
        var skipped = new ArrayList<>(t.events());
        skipped.remove(4);
        BoardTest.bad(() -> Ledger.check(b,4,r,new Mission.Result("LIMIT",2,skipped)));
    }

    static void check30() throws Exception {
        Board b = new Board("C?");
        var log = List.of(new Mission.Event("LOOK",0,2,0,0),new Mission.Event("LIMIT",0,2,0,0));
        BoardTest.bad(() -> Ledger.check(b,2,Rules.CLASSIC,new Mission.Result("LIMIT",1,log)));
        Ledger.check(b,1,Rules.CLASSIC,Mission.run(b,1,i -> false));
    }

    static void check31() throws Exception {
        var t = Mission.run(new Board("C?"),2,i -> i==2);
        Receipts.schedule(t,"2,99");
        BoardTest.bad(() -> Receipts.schedule(t,"3"));
    }

    static void check32() throws Exception {
        var b = new Board("C?");
        var r = new Rules(2,3,1);
        assert Receipts.bill(b,12,r,Mission.run(b,12,i -> i==2,r))
                .equals(new Receipts.Bill(2,4,2,3,1));
    }
}
