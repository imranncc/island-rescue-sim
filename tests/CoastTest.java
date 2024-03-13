import java.util.*;

class CoastTest {
    public static void main(String[] args) throws Exception {
        check40();
        check41();
        check42();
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
}
