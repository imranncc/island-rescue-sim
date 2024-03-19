import java.util.*;

class StudyTest {
    public static void main(String[] args) throws Exception {
        check75();
    }

    static void check75() throws Exception {
        var r = new Relief(new Tides(new Coast("C?"),Map.of(1,new Tides.Window(5,3,1))),
                List.of(new Relief.Party(1,3,2,6)),3,6);
        assert Study.score(r,r.pack()).equals(new Study.Score(3,1,6,2,2,2));
    }
}
