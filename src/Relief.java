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

    enum Status { ELIGIBLE, TOO_LARGE, CUT_OFF, TOO_LATE }

    Status status(int index,int now) {
        Party p=parties.get(index);
        if (now<0 || now>closing) throw new IllegalArgumentException("clock");
        if (p.people>seats) return Status.TOO_LARGE;
        if (tides.coast.homeTimes()[p.tile]==Integer.MAX_VALUE) return Status.CUT_OFF;
        int deadline=Math.min(p.due,closing);
        if (now>deadline || tides.visit(p.tile,now,p.help,deadline).isEmpty()) return Status.TOO_LATE;
        return Status.ELIGIBLE;
    }

    record Stop(int id,Tides.Route path,int ready) {}
    record Run(int start,List<Stop> stops,Tides.Route back,int people) {
        Run { stops=List.copyOf(stops); }
        int end() { return back.end(); }
    }

    Optional<Run> outing(int start,List<Integer> order) {
        if (order.isEmpty() || start<0 || start>closing) throw new IllegalArgumentException("outing");
        int pos=tides.coast.board.camp, time=start, total=0, deadline=closing;
        var stops=new ArrayList<Stop>();
        var visited=new HashSet<Integer>();
        for (int id : order) {
            if (id<0 || id>=parties.size() || !visited.add(id)) throw new IllegalArgumentException("pickup");
            Party party=parties.get(id);
            total += party.people;
            deadline=Math.min(deadline,party.due);
            if (total>seats) return Optional.empty();
            var path=tides.route(pos,party.tile,time);
            if (path.isEmpty()) return Optional.empty();
            time=path.get().end()+party.help;
            if (time>deadline) return Optional.empty();
            stops.add(new Stop(id,path.get(),time));
            pos=party.tile;
        }
        var back=tides.route(pos,tides.coast.board.camp,time);
        if (back.isEmpty() || back.get().end()>deadline) return Optional.empty();
        return Optional.of(new Run(start,stops,back.get(),total));
    }

    record Plan(List<Run> trips) {
        Plan { trips=List.copyOf(trips); }
        int end() { return trips.isEmpty()?0:trips.get(trips.size()-1).end(); }
        int safe() { return trips.stream().mapToInt(Run::people).sum(); }
        List<List<Integer>> orders() {
            return trips.stream().map(r -> r.stops.stream().map(Stop::id).toList()).toList();
        }
    }

    Optional<Plan> play(List<List<Integer>> orders) {
        int now=0;
        var runs=new ArrayList<Run>();
        var used=new HashSet<Integer>();
        for (var order : orders) {
            for (int id : order) if (!used.add(id)) throw new IllegalArgumentException("repeat");
            var next=outing(now,order);
            if (next.isEmpty()) return Optional.empty();
            runs.add(next.get());
            now=next.get().end();
        }
        return Optional.of(new Plan(runs));
    }

    void audit(Plan plan) {
        int clock=0, camp=tides.coast.board.camp;
        var saved=new HashSet<Integer>();
        for (Run trip : plan.trips) {
            int p=camp, load=0, due=closing;
            if (trip.start!=clock || trip.stops.isEmpty()) throw new IllegalArgumentException("trip");
            for (Stop stop : trip.stops) {
                if (stop.id<0 || stop.id>=parties.size() || !saved.add(stop.id))
                    throw new IllegalArgumentException("duplicate or unknown");
                Party party=parties.get(stop.id);
                tides.verify(stop.path,p,party.tile);
                if (stop.path.start()!=clock || stop.ready!=stop.path.end()+party.help)
                    throw new IllegalArgumentException("service");
                load+=party.people;
                due=Math.min(due,party.due);
                p=party.tile;
                clock=stop.ready;
            }
            tides.verify(trip.back,p,camp);
            if (trip.back.start()!=clock || load>seats || load!=trip.people || trip.end()>due)
                throw new IllegalArgumentException("return");
            clock=trip.end();
        }
    }

    enum Order { FIRST_HOME, DUE, LARGEST }

    Plan singles(Order rule) {
        var done = new HashSet<Integer>();
        var runs = new ArrayList<Run>();
        int now=0;
        while (true) {
            Run best=null;
            int rank=Integer.MAX_VALUE;
            for (int id=0;id<parties.size();id++) {
                if (done.contains(id)) continue;
                var one=outing(now,List.of(id));
                if (one.isEmpty()) continue;
                int score=switch (rule) {
                    case FIRST_HOME -> one.get().end();
                    case DUE -> parties.get(id).due;
                    case LARGEST -> -one.get().people;
                };
                if (score<rank || score==rank && one.get().end()<best.end()) {
                    best=one.get();
                    rank=score;
                }
            }
            if (best==null) break;
            done.add(best.stops.get(0).id);
            runs.add(best);
            now=best.end();
        }
        return new Plan(runs);
    }

    Plan pack() {
        var done=new HashSet<Integer>();
        var runs=new ArrayList<Run>();
        int now=0;
        while (true) {
            List<Integer> order=new ArrayList<>();
            Run chosen=null;
            while (true) {
                Run best=null;
                int pick=-1;
                for (int id=0;id<parties.size();id++) {
                    if (done.contains(id)) continue;
                    var trial=new ArrayList<>(order);
                    trial.add(id);
                    var option=outing(now,trial);
                    if (option.isPresent() && (best==null || option.get().end()<best.end())) {
                        best=option.get();
                        pick=id;
                    }
                }
                if (best==null) break;
                done.add(pick);
                order.add(pick);
                chosen=best;
            }
            if (chosen==null) return new Plan(runs);
            runs.add(chosen);
            now=chosen.end();
        }
    }
}
