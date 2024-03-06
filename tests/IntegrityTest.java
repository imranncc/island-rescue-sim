import java.util.*;

class IntegrityTest {
    public static void main(String[] args) throws Exception {
        check26();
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
}
