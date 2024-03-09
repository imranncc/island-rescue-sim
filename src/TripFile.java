import java.util.*;

final class TripFile {

    static int number(String raw, int max) {
        if (!raw.matches("0|[1-9][0-9]{0,5}")) throw new IllegalArgumentException("integer");
        int n = Integer.parseInt(raw);
        if (n > max) throw new IllegalArgumentException("range");
        return n;
    }

    static Mission.Event event(String line) {
        String[] f = line.split(" ",-1);
        if (f.length != 5 || !Set.of("MOVE","LOOK","MISS","DROP","LIMIT","CLEAR","FAULT").contains(f[0]))
            throw new IllegalArgumentException("event");
        return new Mission.Event(f[0],number(f[1],1023),number(f[2],100000),number(f[3],1023),number(f[4],1023));
    }
}
