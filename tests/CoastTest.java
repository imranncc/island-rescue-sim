import java.util.*;

class CoastTest {
    public static void main(String[] args) throws Exception {
        check40();
        check41();
        check42();
        check43();
        check44();
        check45();
    }

    static void check40() throws Exception {
        var c = new Coast("C9?","#..");
        assert c.entry(1)==9 && c.board.tile(2)=='?' && c.entry(0)==1;
        BoardTest.bad(() -> c.entry(3));
        BoardTest.bad(() -> new Coast("C0"));
    }

    static void check41() throws Exception {
        var c = new Coast("C9","..");
        assert c.duration(List.of(0,1))==9 && c.duration(List.of(1,0))==1;
        BoardTest.bad(() -> c.duration(List.of(1,2)));
        BoardTest.bad(() -> c.duration(List.of(0,3)));
    }

    static void check42() throws Exception {
        var c = new Coast("C9?#?","...##");
        assert c.costs(0)[2]==4 && c.costs(0)[4]==Integer.MAX_VALUE;
        assert c.costs(1)[0]==1;
    }

    static void check43() throws Exception {
        var c = new Coast("C9?",".#2","31.");
        int[] back = c.homeTimes();
        assert back[1]==1;
        for (int p=0;p<c.board.size;p++) if (c.board.tile(p)!='#') assert back[p]==c.costs(p)[0];
    }

    static void check44() throws Exception {
        assert new Coast("C.","..").returnWalk(3).equals(List.of(3,1,0));
        assert new Coast("C#?").returnWalk(2).isEmpty();
        var c = new Coast("C9?","...");
        assert c.duration(c.returnWalk(2))==4;
    }

    static void check45() throws Exception {
        var c = new Coast("C9?#?","...##");
        assert c.roundTrips(7).isEmpty();
        assert c.roundTrips(Integer.MAX_VALUE).equals(List.of(new Coast.Reach(2,8)));
    }
}
