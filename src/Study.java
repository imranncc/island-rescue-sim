import java.util.*;

final class Study {

    record Score(int safe, int households, int end, int walking, int waiting, int helping) {}

    static Score score(Relief r, Relief.Plan plan) {
        r.audit(plan);
        int help=0, wait=0, groups=0;
        for (var trip : plan.trips()) {
            wait+=r.tides.waitTime(trip.back());
            for (var stop : trip.stops()) {
                groups++;
                help+=stop.ready()-stop.path().end();
                wait+=r.tides.waitTime(stop.path());
            }
        }
        return new Score(plan.safe(),groups,plan.end(),plan.end()-wait-help,wait,help);
    }

    record Row(String policy,Score score,int gap) {}

    static List<Row> compare(Relief world) {
        var optimal=new Planner(world).best();
        var plans=new LinkedHashMap<String,Relief.Plan>();
        for (var rule : Relief.Order.values()) plans.put(rule.name(),world.singles(rule));
        plans.put("PACK",world.pack());
        plans.put("EXACT",optimal);
        var rows=new ArrayList<Row>();
        plans.forEach((name,plan) -> {
            Score s=score(world,plan);
            if (s.safe>optimal.safe()) throw new IllegalStateException("invalid bound");
            rows.add(new Row(name,s,optimal.safe()-s.safe));
        });
        return List.copyOf(rows);
    }

    record Capacity(int seats,int safe,int time) {}

    static List<Capacity> capacities(Relief r,int maximum) {
        if (maximum<1 || maximum>20 || r.parties.size()>4) throw new IllegalArgumentException("capacity study");
        var result=new ArrayList<Capacity>();
        int last=-1, finish=-1;
        for (int seats=1;seats<=maximum;seats++) {
            var plan=new Planner(new Relief(r.tides,r.parties,seats,r.closing)).best();
            if (plan.safe()<last || plan.safe()==last && plan.end()>finish)
                throw new IllegalStateException("lost feasible schedule");
            if (plan.safe()!=last || plan.end()!=finish)
                result.add(new Capacity(seats,plan.safe(),plan.end()));
            last=plan.safe();
            finish=plan.end();
        }
        return List.copyOf(result);
    }

    record Phase(int shift,int optimal,int packed) {}

    static List<Phase> phases(Relief r,int count) {
        if (count<1 || count>60 || r.parties.size()>4) throw new IllegalArgumentException("phase study");
        var result=new ArrayList<Phase>();
        for (int shift=0;shift<count;shift++) {
            var instance=Recovery.shift(r,shift);
            result.add(new Phase(shift,new Planner(instance).best().safe(),instance.pack().safe()));
        }
        return List.copyOf(result);
    }

    record Margin(int id,int spare) {}

    static List<Margin> margins(Relief r,Relief.Plan p) {
        r.audit(p);
        var result=new ArrayList<Margin>();
        for (var trip : p.trips()) for (var stop : trip.stops())
            result.add(new Margin(stop.id(),Math.min(r.closing,r.parties.get(stop.id()).due())-trip.end()));
        result.sort(Comparator.comparingInt(Margin::spare).thenComparingInt(Margin::id));
        return List.copyOf(result);
    }

    record Trial(int trials,int wins,int ties,int losses,int largestLoss,int firstLoss) {}

    static Trial paired(List<Relief> worlds) {
        if (worlds.isEmpty() || worlds.size()>256) throw new IllegalArgumentException("trial count");
        int wins=0, losses=0, worst=0, first=-1;
        for (int i=0;i<worlds.size();i++) {
            var r=worlds.get(i);
            int delta=score(r,r.pack()).safe-score(r,r.singles(Relief.Order.DUE)).safe;
            if (delta>0) wins++;
            if (delta<0) {
                losses++;
                if (first<0) first=i;
                worst=Math.max(worst,-delta);
            }
        }
        return new Trial(worlds.size(),wins,worlds.size()-wins-losses,losses,worst,first);
    }

    static List<Relief> corridorFamily() {
        var worlds=new ArrayList<Relief>();
        for (int n=1;n<=3;n++) for (int seats=1;seats<=4;seats++)
            for (int close=3;close<=8;close++) for (int help=0;help<=1;help++)
                worlds.add(new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                        new Relief.Party(1,1,help,8),new Relief.Party(2,n,0,5)),seats,close));
        return List.copyOf(worlds);
    }
}
