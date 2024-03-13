import java.util.*;

class TideTest {
    public static void main(String[] args) throws Exception {
        check47();
    }

    static void check47() throws Exception {
        var w = new Tides.Window(6,5,2);
        assert w.delay(5)==0 && w.delay(6)==0 && w.delay(7)==4 && w.delay(4)==1;
        BoardTest.bad(() -> new Tides.Window(0,0,1));
        BoardTest.bad(() -> new Tides.Window(4,1,5));
    }
}
