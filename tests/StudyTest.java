import java.util.*;

class StudyTest {
    public static void main(String[] args) throws Exception {
        check75();
        check76();
        check77();
    }

    static void check75() throws Exception {
        var r = new Relief(new Tides(new Coast("C?"),Map.of(1,new Tides.Window(5,3,1))),
                List.of(new Relief.Party(1,3,2,6)),3,6);
        assert Study.score(r,r.pack()).equals(new Study.Score(3,1,6,2,2,2));
    }

    static void check76() throws Exception {
        var r = new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,1,0,4),new Relief.Party(2,1,0,4)),2,4);
        var rows=Study.compare(r);
        assert rows.size()==5 && rows.get(0).gap()==1 && rows.get(3).gap()==0 && rows.get(4).gap()==0;
    }

    static void check77() throws Exception {
        var r = new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,1,0,6),new Relief.Party(2,1,0,6)),1,6);
        assert Study.capacities(r,5).equals(List.of(new Study.Capacity(1,2,6),new Study.Capacity(2,2,4)));
    }
}
