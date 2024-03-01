import java.util.*;

final class Board {
    private final List<String> rows;
    final int width, size, camp;

    Board(String... lines) {
        if (lines.length < 1 || lines.length > 32) throw new IllegalArgumentException("height");
        rows = List.of(lines);
        width = lines[0].length();
        size = width * lines.length;
        int start = -1;
        for (int y = 0; y < lines.length; y++) {
            String row = lines[y];
            if (row.length() != width || !row.matches("[C.#?]{1,32}"))
                throw new IllegalArgumentException("row " + (y + 1));
            for (int x = 0; x < width; x++) {
                if (row.charAt(x) != 'C') continue;
                if (start >= 0) throw new IllegalArgumentException("duplicate camp");
                start = y * width + x;
            }
        }
        if (start < 0) throw new IllegalArgumentException("missing camp");
        camp = start;
    }

    char tile(int p) {
        Objects.checkIndex(p, size);
        return rows.get(p / width).charAt(p % width);
    }

    List<Integer> neighbors(int p) {
        Objects.checkIndex(p, size);
        var result = new ArrayList<Integer>(4);
        if (p >= width) result.add(p - width);
        if (p % width < width - 1) result.add(p + 1);
        if (p + width < size) result.add(p + width);
        if (p % width > 0) result.add(p - 1);
        return result;
    }
}
