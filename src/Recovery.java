import java.util.*;

final class Recovery {

    static Relief shift(Relief r,int ticks) {
        var gates=new HashMap<Integer,Tides.Window>();
        for (var e : r.tides.gates.entrySet()) {
            var w=e.getValue();
            int start=Math.floorMod(w.start()+Math.floorMod(ticks,w.period()),w.period());
            gates.put(e.getKey(),new Tides.Window(w.period(),start,w.length()));
        }
        return new Relief(new Tides(r.tides.coast,gates),r.parties,r.seats,r.closing);
    }

    static Relief block(Relief r,Set<Integer> closed) {
        var b=r.tides.coast.board;
        for (int q : closed) {
            r.tides.coast.entry(q);
            if (b.tile(q)!='.') throw new IllegalArgumentException("only transit land");
        }
        String[] rows=new String[b.size/b.width];
        for (int y=0;y<rows.length;y++) {
            var row=new StringBuilder();
            for (int x=0;x<b.width;x++) {
                int q=y*b.width+x;
                char c=b.tile(q);
                if (closed.contains(q)) c='#';
                else if (c=='.') c=(char)('0'+r.tides.coast.entry(q));
                row.append(c);
            }
            rows[y]=row.toString();
        }
        var gates=new HashMap<>(r.tides.gates);
        closed.forEach(gates::remove);
        return new Relief(new Tides(new Coast(rows),gates),r.parties,r.seats,r.closing);
    }

    static Relief delay(Relief r,int id,int ticks) {
        if (id<0 || id>=r.parties.size() || ticks<0 || ticks>100) throw new IllegalArgumentException("delay");
        var roster=new ArrayList<>(r.parties);
        var p=roster.get(id);
        roster.set(id,new Relief.Party(p.tile(),p.people(),p.help()+ticks,p.due()));
        return new Relief(r.tides,roster,r.seats,r.closing);
    }

    record Checkpoint(int completed,int people,int clock,List<Integer> waiting) {}

    static Checkpoint checkpoint(Relief r,Relief.Plan plan,int count) {
        if (count<0 || count>plan.trips().size()) throw new IllegalArgumentException("checkpoint");
        var prefix=new Relief.Plan(plan.trips().subList(0,count));
        r.audit(prefix);
        Set<Integer> done=new HashSet<>();
        prefix.orders().forEach(done::addAll);
        List<Integer> waiting=new ArrayList<>();
        for (int i=0;i<r.parties.size();i++) if (!done.contains(i)) waiting.add(i);
        return new Checkpoint(count,prefix.safe(),prefix.end(),List.copyOf(waiting));
    }

    static void compatible(Relief old,Relief next,Relief.Plan plan,int count) {
        var cp=checkpoint(old,plan,count);
        var a=old.tides.coast.board;
        var b=next.tides.coast.board;
        if (a.size!=b.size || a.width!=b.width || a.camp!=b.camp || old.parties.size()!=next.parties.size()
                || next.closing<cp.clock) throw new IllegalArgumentException("different incident");
        for (int i=0;i<old.parties.size();i++) {
            var was=old.parties.get(i);
            var now=next.parties.get(i);
            if (was.tile()!=now.tile() || was.people()!=now.people() || was.due()!=now.due())
                throw new IllegalArgumentException("changed roster");
        }

    }

    record Continuation(Checkpoint before,Relief.Plan after) {
        int safe() { return before.people + after.safe(); }
        int end() { return after.trips().isEmpty()?before.clock:after.end(); }
    }

    static Continuation resume(Relief old,Relief next,Relief.Plan plan,int count) {
        compatible(old,next,plan,count);
        var cp=checkpoint(old,plan,count);
        int time=cp.clock;
        var trips=new ArrayList<Relief.Run>();
        var pending=new ArrayList<>(cp.waiting);
        while (!pending.isEmpty()) {
            Relief.Run best=null;
            for (int id : pending) {
                var option=next.outing(time,List.of(id));
                if (option.isPresent() && (best==null || option.get().end()<best.end())) best=option.get();
            }
            if (best==null) break;
            pending.remove(Integer.valueOf(best.stops().get(0).id()));
            trips.add(best);
            time=best.end();
        }
        return new Continuation(cp,new Relief.Plan(trips));
    }

    record Impact(int tile,int lost,int extraTime) {}

    static List<Impact> cuts(Relief r) {
        if (r.parties.size()>4 || r.tides.coast.board.size>25) throw new IllegalArgumentException("cut study");
        var baseline=new Planner(r).best();
        var impacts=new ArrayList<Impact>();
        for (int p=0;p<r.tides.coast.board.size;p++) if (r.tides.coast.board.tile(p)=='.') {
            var altered=new Planner(block(r,Set.of(p))).best();
            if (altered.safe()!=baseline.safe() || altered.end()!=baseline.end())
                impacts.add(new Impact(p,baseline.safe()-altered.safe(),altered.end()-baseline.end()));
        }
        return List.copyOf(impacts);
    }
}
