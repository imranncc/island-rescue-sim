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

    Optional<Relief.Run> fastest(int mask,int time) {
        if (people(mask)==0 || people(mask)>world.seats) return Optional.empty();
        return Optional.ofNullable(order(mask,time,new ArrayList<>(),null));
    }

    private Relief.Run order(int remaining,int time,List<Integer> path,Relief.Run best) {
        if (remaining==0) {
            var option=world.outing(time,path);
            if (option.isPresent() && (best==null || option.get().end()<best.end())) return option.get();
            return best;
        }
        for (int i=0;i<world.parties.size();i++) {
            if ((remaining & 1<<i)==0) continue;
            path.add(i);
            best=order(remaining ^ (1<<i),time,path,best);
            path.remove(path.size()-1);
        }
        return best;
    }

    List<Optional<Relief.Plan>> table() {
        List<Optional<Relief.Plan>> rows=new ArrayList<>(Collections.nCopies(states,Optional.empty()));
        rows.set(0,Optional.of(new Relief.Plan(List.of())));
        for (int used=0;used<states;used++) {
            if (rows.get(used).isEmpty()) continue;
            var base=rows.get(used).get();
            for (int load : loads(used)) {
                var next=fastest(load,base.end());
                if (next.isEmpty()) continue;
                int combined=used|load;
                if (rows.get(combined).isPresent() && rows.get(combined).get().end()<=next.get().end()) continue;
                var runs=new ArrayList<>(base.trips());
                runs.add(next.get());
                rows.set(combined,Optional.of(new Relief.Plan(runs)));
            }
        }
        return List.copyOf(rows);
    }

    static final Comparator<Relief.Plan> PREFERENCE =
            Comparator.comparingInt(Relief.Plan::safe).reversed().thenComparingInt(Relief.Plan::end);

    Relief.Plan best() {
        return table().stream().flatMap(Optional::stream).min(PREFERENCE).orElseThrow();
    }

    List<Relief.Plan> frontier() {
        var sorted=table().stream().flatMap(Optional::stream)
                .sorted(Comparator.comparingInt(Relief.Plan::end).thenComparing(PREFERENCE)).toList();
        int best=-1;
        var result=new ArrayList<Relief.Plan>();
        for (var plan : sorted) if (plan.safe()>best) {
            result.add(plan);
            best=plan.safe();
        }
        return List.copyOf(result);
    }

    List<Integer> unavoidable() {
        var rows=table();
        int max=-1, common=0;
        for (int mask=0;mask<states;mask++) if (rows.get(mask).isPresent()) {
            int count=people(mask);
            if (count>max) { max=count; common=mask; }
            else if (count==max) common &= mask;
        }
        List<Integer> ids=new ArrayList<>();
        for (int i=0;i<world.parties.size();i++) if ((common & 1<<i)!=0) ids.add(i);
        return List.copyOf(ids);
    }
}
