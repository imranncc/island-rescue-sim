import java.util.*;

class RecoveryTest {
    public static void main(String[] args) throws Exception {
        check68();
        check69();
    }

    static void check68() throws Exception {
        var r = new Relief(new Tides(new Coast("C?"),Map.of(1,new Tides.Window(5,1,1))),
                List.of(new Relief.Party(1,1,0,2)),1,2);
        assert Recovery.shift(r,-1).pack().safe()==0;
        assert Recovery.shift(r,5).pack().equals(r.pack()) && r.pack().safe()==1;
    }

    static void check69() throws Exception {
        var r = new Relief(new Tides(new Coast("C.?","2.."),Map.of(1,new Tides.Window(1,0,1))),
                List.of(new Relief.Party(2,1,0,8)),1,8);
        var cut=Recovery.block(r,Set.of(1));
        assert cut.tides.gates.isEmpty() && cut.tides.coast.entry(3)==2;
        assert cut.pack().safe()==0 && r.pack().safe()==1;
        BoardTest.bad(() -> Recovery.block(r,Set.of(2)));
        BoardTest.bad(() -> Recovery.block(r,Set.of(0)));
    }
}
