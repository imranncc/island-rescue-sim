import java.util.*;

class PartyTest {
    public static void main(String[] args) throws Exception {
        check54();
    }

    static void check54() throws Exception {
        var t = new Tides(new Coast("C?"),Map.of());
        var a = new Relief.Party(1,4,2,12);
        assert new Relief(t,List.of(a),2,10).parties.size()==1;
        BoardTest.bad(() -> new Relief(t,List.of(a,a),2,10));
        BoardTest.bad(() -> new Relief(t,List.of(),2,10));
        BoardTest.bad(() -> new Relief(t,List.of(new Relief.Party(0,1,0,4)),2,10));
    }
}
