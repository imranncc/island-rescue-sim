import java.util.*;

final class Relief {
    record Party(int tile,int people,int help,int due) {
        Party {
            if (people<1 || people>20 || help<0 || help>100 || due<0 || due>100000)
                throw new IllegalArgumentException("party");
        }
    }

    final Tides tides;
    final List<Party> parties;
    final int seats, closing;

    Relief(Tides tides, List<Party> parties, int seats, int closing) {
        if (seats<1 || seats>20 || closing<0 || closing>100000 || parties.size()>12)
            throw new IllegalArgumentException("scenario");
        Set<Integer> sites = new HashSet<>();
        for (var party : parties) {
            tides.coast.entry(party.tile);
            if (tides.coast.board.tile(party.tile)!='?' || !sites.add(party.tile))
                throw new IllegalArgumentException("site");
        }
        for (int p=0;p<tides.coast.board.size;p++)
            if (tides.coast.board.tile(p)=='?' && !sites.contains(p))
                throw new IllegalArgumentException("missing party");
        this.tides=tides;
        this.parties=List.copyOf(parties);
        this.seats=seats;
        this.closing=closing;
    }
}
