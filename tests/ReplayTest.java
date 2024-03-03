import java.nio.file.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

class ReplayTest {
    static void replay(String file, String budget, String faults) throws Exception {
        var output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try {
            System.setOut(new PrintStream(output,true,StandardCharsets.UTF_8));
            Shoal.main(new String[]{"examples/spit.txt",budget,faults});
        } finally {
            System.setOut(original);
        }
        String expected = Files.readString(Path.of("examples",file+".txt"));
        assert output.toString(StandardCharsets.UTF_8).replace("\r\n","\n")
                .equals(expected.replace("\r\n","\n")) : file;
    }
    public static void main(String[] args) throws Exception {
        replay("returns","4","-");
        replay("short","3","-");
        replay("interrupted","4","3,4");
    }
}
