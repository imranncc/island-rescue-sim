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

    record Ticket(Board board, int budget, Rules rules, String misses) {
        Ticket {
            if (budget < rules.close() || budget > 100000) throw new IllegalArgumentException("budget");
            Outages.parse(misses);
        }

        String header() {
            var cells = new StringBuilder();
            for (int p = 0; p < board.size; p++) {
                if (p > 0 && p % board.width == 0) cells.append('/');
                cells.append(board.tile(p));
            }
            return "SHOAL1 " + cells + " " + budget + " " + misses + " "
                    + rules.look() + "," + rules.close() + "," + rules.seats();
        }
    }

    static Ticket ticket(String text) {
        if (text.length() > 1440) throw new IllegalArgumentException("header size");
        String[] f = text.split(" ",-1);
        if (f.length != 5 || !f[0].equals("SHOAL1")) throw new IllegalArgumentException("version");
        return new Ticket(new Board(f[1].split("/",-1)),number(f[2],100000),Shoal.rules(f[4]),f[3]);
    }

    static List<String> capture(Ticket t) {
        var result = Mission.run(t.board,t.budget,Outages.parse(t.misses),t.rules);
        var rows = new ArrayList<String>();
        rows.add(t.header());
        rows.addAll(Trace.lines(result));
        return List.copyOf(rows);
    }

    static Receipts.Bill inspect(List<String> lines) {
        if (lines.isEmpty()) throw new IllegalArgumentException("missing ticket");
        Ticket t = ticket(lines.get(0));
        var result = decode(lines.subList(1,lines.size()));
        Receipts.schedule(result,t.misses);
        return Receipts.bill(t.board,t.budget,t.rules,result);
    }

    static void exact(List<String> lines) {
        inspect(lines);
        Ticket t = ticket(lines.get(0));
        Trace.verify(t.board,t.budget,t.rules,t.misses,lines.subList(1,lines.size()));
    }

    static List<String> read(java.io.InputStream in) throws java.io.IOException {
        List<String> lines = new ArrayList<>();
        StringBuilder row = new StringBuilder();
        boolean cr = false;
        for (int c; (c = in.read()) >= 0;) {
            if (cr && c != '\n') throw new IllegalArgumentException("line ending");
            cr = c == '\r';
            if (cr) continue;
            if (c == '\n') {
                if (lines.size() >= 103076) throw new IllegalArgumentException("too many lines");
                lines.add(row.toString());
                row.setLength(0);
            } else {
                if (c < 32 || c > 126 || row.length() >= (lines.isEmpty() ? 1440 : 64))
                    throw new IllegalArgumentException("bad text");
                row.append((char)c);
            }
        }
        if (cr || (row.length() != 0 && lines.size() >= 103076))
            throw new IllegalArgumentException("incomplete record");
        if (row.length() > 0) lines.add(row.toString());
        return lines;
    }

    static String report(String mode,List<String> rows) {
        if (mode.equals("exact")) exact(rows);
        else if (!mode.equals("inspect")) throw new IllegalArgumentException("mode");
        var bill = inspect(rows);
        return mode + " spent=" + bill.spent() + " left=" + bill.unspent();
    }

    public static void main(String[] args) {
        try {
            if (args.length == 2 && args[0].equals("capture"))
                capture(ticket(args[1])).forEach(System.out::println);
            else if (args.length == 1) System.out.println(report(args[0],read(new java.io.BufferedInputStream(System.in))));
            else throw new IllegalArgumentException("usage");
            if (System.out.checkError()) System.exit(3);
        } catch (IllegalArgumentException | java.io.IOException e) {
            System.err.println("Check the receipt and mode.");
            System.exit(2);
        }
    }
}
