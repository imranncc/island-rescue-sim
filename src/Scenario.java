import java.util.*;

final class Scenario {

    record Header(Coast coast,int seats,int closing) {}

    static Header header(String line) {
        String[] f=line.split(" ",-1);
        if (f.length!=4 || !f[0].equals("COAST1") || f[1].length()>127)
            throw new IllegalArgumentException("header");
        var coast=new Coast(f[1].split("/",-1));
        int seats=TripFile.number(f[2],20);
        if (coast.board.size>64 || seats==0) throw new IllegalArgumentException("bounds");
        return new Header(coast,seats,TripFile.number(f[3],100000));
    }

    static Relief parse(List<String> rows) {
        if (rows.isEmpty() || rows.size()>71) throw new IllegalArgumentException("size");
        var h=header(rows.get(0));
        var groups=new ArrayList<Relief.Party>();
        var gates=new TreeMap<Integer,Tides.Window>();
        for (int i=1;i<rows.size();i++) {
            String[] f=rows.get(i).split(" ",-1);
            if (f.length!=5) throw new IllegalArgumentException("field count");
            int tile=TripFile.number(f[1],h.coast.board.size-1);
            int a=TripFile.number(f[2],60), b=TripFile.number(f[3],100), c=TripFile.number(f[4],100000);
            if (f[0].equals("party")) groups.add(new Relief.Party(tile,a,b,c));
            else if (f[0].equals("gate")) {
                if (gates.put(tile,new Tides.Window(a,b,c))!=null) throw new IllegalArgumentException("duplicate gate");
            } else throw new IllegalArgumentException("record type");
        }
        if (groups.size()>6) throw new IllegalArgumentException("roster");
        return new Relief(new Tides(h.coast,gates),groups,h.seats,h.closing);
    }

    static List<String> encode(Relief r) {
        var coast=r.tides.coast;
        var board=coast.board;
        if (board.size>64 || r.parties.size()>6) throw new IllegalArgumentException("size");
        StringBuilder grid=new StringBuilder();
        for (int p=0;p<board.size;p++) {
            if (p>0 && p%board.width==0) grid.append('/');
            char c=board.tile(p);
            if (c=='.' && coast.entry(p)>1) c=(char)('0'+coast.entry(p));
            grid.append(c);
        }
        List<String> lines=new ArrayList<>();
        lines.add("COAST1 "+grid+" "+r.seats+" "+r.closing);
        for (var p : r.parties) lines.add("party "+p.tile()+" "+p.people()+" "+p.help()+" "+p.due());
        new TreeMap<>(r.tides.gates).forEach((id,w) ->
                lines.add("gate "+id+" "+w.period()+" "+w.start()+" "+w.length()));
        return List.copyOf(lines);
    }

    static List<String> comparison(Relief r) {
        var lines=new ArrayList<String>();
        lines.add("policy safe groups finish walk wait help gap");
        for (var row : Study.compare(r)) {
            var s=row.score();
            lines.add(row.policy()+" "+s.safe()+" "+s.households()+" "+s.end()+" "
                    +s.walking()+" "+s.waiting()+" "+s.helping()+" "+row.gap());
        }
        return List.copyOf(lines);
    }

    static List<String> itinerary(Relief r,Relief.Plan plan) {
        r.audit(plan);
        var lines=new ArrayList<String>();
        for (var run : plan.trips()) {
            lines.add("leave "+run.start());
            for (var stop : run.stops()) {
                legs(lines,stop.path(),r.tides);
                lines.add("help "+stop.id()+" "+stop.ready());
            }
            legs(lines,run.back(),r.tides);
            lines.add("home "+run.end()+" "+run.people());
        }
        lines.add("safe "+plan.safe()+" finish "+plan.end());
        return List.copyOf(lines);
    }

    private static void legs(List<String> rows,Tides.Route path,Tides tides) {
        for (var leg : path.legs()) {
            int pause=leg.elapsed()-tides.coast.entry(leg.to());
            if (pause>0) rows.add("wait "+leg.from()+" "+pause);
            rows.add("reach "+leg.to()+" "+leg.arrive());
        }
    }

    static Relief read(java.io.InputStream stream) throws java.io.IOException {
        byte[] data=stream.readNBytes(4097);
        if (data.length>4096) throw new IllegalArgumentException("size");
        return parse(TripFile.read(new java.io.ByteArrayInputStream(data)));
    }

    static List<String> execute(String mode,Relief r) {
        return switch (mode) {
            case "compare" -> comparison(r);
            case "plan" -> itinerary(r,new Planner(r).best());
            case "normalize" -> encode(r);
            default -> throw new IllegalArgumentException("mode");
        };
    }

    public static void main(String[] args) {
        try {
            if (args.length!=1) throw new IllegalArgumentException("usage");
            execute(args[0],read(System.in)).forEach(System.out::println);
            if (System.out.checkError()) System.exit(3);
        } catch (IllegalArgumentException | java.io.IOException e) {
            System.err.println("Check scenario format, limits and mode.");
            System.exit(2);
        }
    }
}
