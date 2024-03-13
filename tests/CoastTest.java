import java.util.*;

class CoastTest {
    public static void main(String[] args) throws Exception {
        check40();
        check41();
        check42();
        check43();
        check44();
        check45();
        check46();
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

    static void check46() throws Exception {
        for (int id=0;id<81;id++) {
            String row = "C";
            for (int k=id, j=0;j<4;j++,k/=3) row += ".#7".charAt(k%3);
            row += "?";
            Coast c = new Coast(row.substring(0,3),row.substring(3));
            int[][] d = new int[6][6];
            for (int a=0;a<6;a++) for (int b=0;b<6;b++) {
                boolean adjacent = Math.abs(a/3-b/3)+Math.abs(a%3-b%3)==1;
                d[a][b] = a==b ? 0 : adjacent && row.charAt(b)!='#' ? (row.charAt(b)=='7'?7:1) : 999;
            }
            for (int k=0;k<6;k++) for (int a=0;a<6;a++) for (int b=0;b<6;b++)
                d[a][b]=Math.min(d[a][b],d[a][k]+d[k][b]);
            for (int a=0;a<6;a++) if (row.charAt(a)!='#') for (int b=0;b<6;b++)
                assert c.costs(a)[b]==(d[a][b]==999?Integer.MAX_VALUE:d[a][b]);
        }
    }
}
