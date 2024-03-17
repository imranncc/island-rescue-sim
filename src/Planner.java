import java.util.*;

final class Planner {
    final Relief world;
    final int states;

    Planner(Relief world) {
        if (world.parties.size()>6 || world.tides.coast.board.size>64)
            throw new IllegalArgumentException("exact search supports six households and 64 tiles");
        this.world=world;
        states=1<<world.parties.size();
    }

    int people(int mask) {
        if (mask<0 || mask>=states) throw new IllegalArgumentException("subset");
        int total=0;
        for (int i=0;i<world.parties.size();i++)
            if ((mask & 1<<i)!=0) total+=world.parties.get(i).people();
        return total;
    }

    List<Integer> loads(int used) {
        people(used);
        var options=new ArrayList<Integer>();
        for (int mask=1;mask<states;mask++)
            if ((mask & used)==0 && people(mask)<=world.seats) options.add(mask);
        return List.copyOf(options);
    }
}
