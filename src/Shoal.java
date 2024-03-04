import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;

public class Shoal {
    static Rules rules(String value) {
        if (!value.matches("(0|[1-9][0-9]{0,2}),(0|[1-9][0-9]{0,2}),[1-9][0-9]{0,3}"))
            throw new IllegalArgumentException("rules");
        String[] parts = value.split(",");
        return new Rules(Integer.parseInt(parts[0]),Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
    }

    static Mission.Result simulate(String[] args) throws IOException {
        if (args.length < 2 || args.length > 4 || !args[1].matches("0|[1-9][0-9]{0,5}"))
            throw new IllegalArgumentException("arguments");
        Path path = Path.of(args[0]);
        if (!Files.isRegularFile(path,LinkOption.NOFOLLOW_LINKS)) throw new IOException();
        byte[] bytes;
        try (var stream = Files.newInputStream(path,LinkOption.NOFOLLOW_LINKS)) {
            bytes = stream.readNBytes(1089);
        }
        if (bytes.length > 1088) throw new IllegalArgumentException("map size");
        Board board = new Board(new String(bytes,StandardCharsets.US_ASCII).lines().toArray(String[]::new));
        return Mission.run(board,Integer.parseInt(args[1]),Outages.parse(args.length >= 3 ? args[2] : "-"),
                args.length == 4 ? rules(args[3]) : Rules.CLASSIC);
    }

    public static void main(String[] args) {
        try {
            var result = simulate(args);
            System.out.println("event tile left aboard safe");
            for (var e : result.events())
                System.out.println(e.kind()+" "+e.position()+" "+e.left()+" "+e.aboard()+" "+e.safe());
            System.out.println("surveyed " + result.surveyed());
            if (System.out.checkError()) System.exit(3);
        } catch (IOException | IllegalArgumentException ex) {
            System.err.println("Check local map, budget and optional missed attempts.");
            System.exit(2);
        }
    }
}
