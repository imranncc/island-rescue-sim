import java.util.*;

final class Islands {
    // Consume exactly one draw per tile, including the camp.
    static String[] scatter(int width, int height, int water, long seed) {
        if (width < 1 || height < 1 || width > 32 || height > 32 || water < 0 || water > 100)
            throw new IllegalArgumentException("dimensions or water");
        Random random = new Random(seed);
        String[] rows = new String[height];
        for (int y = 0; y < height; y++) {
            StringBuilder row = new StringBuilder();
            for (int x = 0; x < width; x++) {
                int draw = random.nextInt(1000);
                row.append(x == width/2 && y == height/2 ? 'C' :
                        draw < water*10 ? '#' : draw % 5 == 0 ? '?' : '.');
            }
            rows[y] = row.toString();
        }
        return rows;
    }

    public static void main(String[] args) {
        try {
            if (args.length != 4) throw new IllegalArgumentException();
            String[] rows = scatter(Integer.parseInt(args[0]),Integer.parseInt(args[1]),
                    Integer.parseInt(args[2]),Long.parseLong(args[3]));
            for (String row : rows) System.out.println(row);
        } catch (IllegalArgumentException ex) {
            System.err.println("Use width height waterPercent seed");
            System.exit(2);
        }
    }
}
