import java.util.*;

final class Tides {
    record Window(int period,int start,int length) {
        Window {
            if (period<1 || period>60 || start<0 || start>=period || length<1 || length>period)
                throw new IllegalArgumentException("window");
        }

        int delay(int time) {
            if (time<0) throw new IllegalArgumentException("time");
            int phase = Math.floorMod(time-start,period);
            return phase < length ? 0 : period-phase;
        }
    }
}
