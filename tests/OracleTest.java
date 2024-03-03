import java.util.*;

class OracleTest {
    // Flood a nine-bit mask with shifts. No production neighbor or route calls.
    static int adjacent(int bits) {
        return ((bits & 0b011011011) << 1 | (bits & 0b110110110) >> 1 |
                bits << 3 | bits >> 3) & 511;
    }

    public static void main(String[] args) {
        for (int mask = 0; mask < 512; mask++) {
            if ((mask & 16) == 0) continue;
            int reachable = 16;
            for (int round = 0; round < 8; round++)
                reachable |= adjacent(reachable) & mask;
            StringBuilder rows = new StringBuilder();
            for (int i = 0; i < 9; i++)
                rows.append(i == 4 ? 'C' : (mask & 1 << i) == 0 ? '#' : '?');
            Board b = new Board(rows.substring(0,3),rows.substring(3,6),rows.substring(6));
            for (int budget = 0; budget <= 16; budget++) {
                var result = Mission.run(b,budget,i -> false);
                int seen = 0, tile = 4, left = budget;
                for (var e : result.events()) {
                    int bit = 1 << e.position();
                    assert (bit & mask) != 0;
                    if (e.kind().equals("MOVE")) {
                        assert (adjacent(1 << tile) & bit) != 0;
                        tile = e.position();
                        left--;
                    }
                    if (e.kind().equals("LOOK")) {
                        assert (seen & bit) == 0;
                        seen |= bit;
                    }
                    assert e.position() == tile && e.left() == left && left >= 0;
                }
                assert tile == 4 && result.last().safe() == Integer.bitCount(seen)-1;
                assert result.reason().equals("CLEAR") == (seen == reachable);
            }
            var full = Mission.run(b,80,i -> false);
            assert full.surveyed() == Integer.bitCount(reachable);
            assert full.last().safe() == full.surveyed()-1;
        }
    }
}
