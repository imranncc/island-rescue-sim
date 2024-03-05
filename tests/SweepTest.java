import java.util.*;
class SweepTest {
    public static void main(String[] args) {
        Board board = new Board("C??");
        var rows = Sweep.compare(board,new Rules(1,2,1),12);
        assert rows.equals(List.of(new Sweep.Row(2,"LIMIT",0,0,2),
                new Sweep.Row(3,"LIMIT",1,0,3),new Sweep.Row(6,"LIMIT",2,1,6),
                new Sweep.Row(11,"CLEAR",3,2,11))) : rows;
        assert Sweep.compare(board,new Rules(1,2,2),12).get(3).budget() == 9;
        BoardTest.bad(() -> Sweep.compare(board,Rules.CLASSIC,201));
        BoardTest.bad(() -> Sweep.compare(board,new Rules(0,2,1),1));
    }
}
