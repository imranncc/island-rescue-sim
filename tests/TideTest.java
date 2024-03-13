import java.util.*;

class TideTest {
    public static void main(String[] args) throws Exception {
        check47();
        check48();
    }

    static void check47() throws Exception {
        var w = new Tides.Window(6,5,2);
        assert w.delay(5)==0 && w.delay(6)==0 && w.delay(7)==4 && w.delay(4)==1;
        BoardTest.bad(() -> new Tides.Window(0,0,1));
        BoardTest.bad(() -> new Tides.Window(4,1,5));
    }

    static void check48() throws Exception {
        var c = new Coast("C3#");
        var w = new Tides.Window(6,5,1);
        var map = new HashMap<Integer,Tides.Window>();
        map.put(1,w);
        var t = new Tides(c,map);
        map.clear();
        assert t.arrival(0,1,0)==5 && t.arrival(0,1,3)==11;
        BoardTest.bad(() -> new Tides(c,Map.of(0,w)));
        BoardTest.bad(() -> new Tides(c,Map.of(2,w)));
    }
}
