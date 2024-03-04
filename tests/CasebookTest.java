import java.nio.file.*;
import java.util.*;
class CasebookTest {
    public static void main(String[] args) throws Exception {
        List<String> cases = Files.readAllLines(Path.of("examples/cases.tsv"));
        assert cases.size() == 9;
        for (String line : cases.subList(1,cases.size())) {
            String[] f = line.split("\t");
            String file = "examples/"+f[0]+".txt";
            var t = Shoal.simulate(new String[]{file,f[1],f[2],f[3]});
            Board b = new Board(Files.readAllLines(Path.of(file)).toArray(String[]::new));
            Ledger.check(b,Integer.parseInt(f[1]),Shoal.rules(f[3]),t);
            assert String.join(" ",f[4],f[5],f[6],f[7]).equals(
                    t.reason()+" "+t.surveyed()+" "+t.last().safe()+" "+t.last().left()) : line+" "+t;
        }
    }
}
