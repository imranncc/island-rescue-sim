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
}
