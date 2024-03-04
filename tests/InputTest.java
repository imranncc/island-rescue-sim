import java.nio.file.*;
import java.util.*;

class InputTest {
    public static void main(String[] args) throws Exception {
        Path dir = Files.createTempDirectory("shoal-input");
        Path file = dir.resolve("private-name");
        Path link = dir.resolve("alias");
        try {
            Files.createSymbolicLink(link,file);
            for (String input : List.of("","C\n..","CC","C\u0000","C".repeat(1089),"C")) {
                Files.writeString(file,input);
                Path target = input.equals("C") ? link : file;
                var proc = new ProcessBuilder(Path.of(System.getProperty("java.home"),"bin","java").toString(),
                        "-cp",System.getProperty("java.class.path"),"Shoal",target.toString(),"8").start();
                assert proc.waitFor() == 2;
                assert proc.getInputStream().readAllBytes().length == 0;
                assert new String(proc.getErrorStream().readAllBytes()).strip()
                        .equals("Check local map, budget and optional missed attempts.");
            }
        } finally {
            Files.deleteIfExists(link);
            Files.deleteIfExists(file);
            Files.deleteIfExists(dir);
        }
    }
}
