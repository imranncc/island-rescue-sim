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

    static Mission.Result decode(List<String> lines) {
        int n = lines.size();
        if (n < 3 || n > 103075 || !lines.get(0).equals("event tile left aboard safe"))
            throw new IllegalArgumentException("header or size");
        String footer = lines.get(n-1);
        if (!footer.startsWith("surveyed ")) throw new IllegalArgumentException("footer");
        List<Mission.Event> events = new ArrayList<>();
        for (int i = 1; i < n-1; i++) {
            var e = event(lines.get(i));
            boolean terminal = Set.of("CLEAR","FAULT","LIMIT").contains(e.kind());
            if (terminal != (i == n-2)) throw new IllegalArgumentException("terminal event");
            events.add(e);
        }
        return new Mission.Result(events.get(events.size()-1).kind(),number(footer.substring(9),1024),events);
    }
}
