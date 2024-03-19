import java.util.*;

class RecoveryTest {
    public static void main(String[] args) throws Exception {
        check68();
        check69();
        check70();
        check71();
        check72();
        check73();
        check74();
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

    static void check70() throws Exception {
        var r = new Relief(new Tides(new Coast("C?"),Map.of()),List.of(new Relief.Party(1,2,0,2)),2,6);
        assert r.pack().safe()==2 && Recovery.delay(r,0,1).pack().safe()==0;
        BoardTest.bad(() -> Recovery.delay(Recovery.delay(r,0,5),0,100));
    }

    static void check71() throws Exception {
        var r = new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,1,0,8),new Relief.Party(2,1,0,8)),1,8);
        assert Recovery.checkpoint(r,r.pack(),1).equals(new Recovery.Checkpoint(1,1,2,List.of(1)));
        BoardTest.bad(() -> Recovery.checkpoint(r,r.pack(),3));
    }

    static void check72() throws Exception {
        var r = new Relief(new Tides(new Coast("C?"),Map.of()),List.of(new Relief.Party(1,1,0,4)),2,4);
        Recovery.compatible(r,Recovery.delay(r,0,1),r.pack(),1);
        BoardTest.bad(() -> Recovery.compatible(r,new Relief(r.tides,List.of(new Relief.Party(1,2,0,4)),2,4),r.pack(),1));
        BoardTest.bad(() -> Recovery.compatible(r,new Relief(r.tides,r.parties,2,1),r.pack(),1));
    }

    static void check73() throws Exception {
        var r = new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,1,0,6),new Relief.Party(2,1,0,6)),1,6);
        var c=Recovery.resume(r,r,r.pack(),1);
        assert c.safe()==2 && c.end()==6 && c.after().trips().get(0).start()==2;
        var shortRun=Recovery.resume(r,Recovery.delay(r,1,1),r.pack(),1);
        assert shortRun.safe()==1 && shortRun.end()==2;
    }

    static void check74() throws Exception {
        var roster=List.of(new Relief.Party(2,2,0,10));
        var r = new Relief(new Tides(new Coast("C.?","..."),Map.of()),roster,2,10);
        assert Recovery.cuts(r).equals(List.of(new Recovery.Impact(1,0,4)));
        var thin=new Relief(new Tides(new Coast("C.?"),Map.of()),roster,2,10);
        assert Recovery.cuts(thin).get(0).lost()==2;
    }
}
