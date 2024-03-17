import java.util.*;

class RecoveryTest {
    public static void main(String[] args) throws Exception {
        check68();
    }

    static void check68() throws Exception {
        var r = new Relief(new Tides(new Coast("C?"),Map.of(1,new Tides.Window(5,1,1))),
                List.of(new Relief.Party(1,1,0,2)),1,2);
        assert Recovery.shift(r,-1).pack().safe()==0;
        assert Recovery.shift(r,5).pack().equals(r.pack()) && r.pack().safe()==1;
    }
}
