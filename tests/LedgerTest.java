import java.util.*;
class LedgerTest {
    public static void main(String[] args) {
        Board b = new Board("C??");
        Rules r = new Rules(1,2,1);
        var trip = Mission.run(b,11,i -> false,r);
        Ledger.check(b,11,r,trip);
        for (var forged : List.of(new Mission.Event("MOVE",2,9,0,0),
                new Mission.Event("MOVE",1,10,0,0),new Mission.Event("MOVE",1,9,0,1),
                new Mission.Event("LOOK",0,9,0,0),new Mission.Event("CLEAR",0,8,0,0))) {
            var events = new ArrayList<>(trip.events());
            events.set(1,forged);
            BoardTest.bad(() -> Ledger.check(b,11,r,new Mission.Result("CLEAR",3,events)));
        }
        BoardTest.bad(() -> Ledger.check(b,11,r,new Mission.Result("CLEAR",2,trip.events())));
        BoardTest.bad(() -> Ledger.check(b,11,r,new Mission.Result("CLEAR",3,List.of())));
    }
}
