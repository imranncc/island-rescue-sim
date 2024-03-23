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
}
