import java.awt.Graphics;
import java.awt.Color;

public class GridObject {
    public static final int TILE_SIZE = 20;
    private static final String[] FILLS = {"empty", "grass", "dirt", "sand", "water"};
    private static final String[] ACCESSORIES = {"empty", "tree", "boulder"};
    private static final Color[] COLORS = {null, Color.GREEN, new Color(139, 90, 43),
        new Color(237, 210, 150), Color.BLUE};
    private static final Color LEAVES = new Color(30, 110, 40);
    private int fill, acc;

    public GridObject() {
        this(0, 0);
    }

    public GridObject(int fill) {
        this(fill, 0);
    }

    public GridObject(int fill, int acc) {
        setFill(fill);
        setAcc(acc);
    }

    public GridObject(String name) {
        this();
        for (int i = 0; i < FILLS.length; i++) {
            if (FILLS[i].equals(name)) {
                fill = i;
                return;
            }
        }
        for (int i = 1; i < ACCESSORIES.length; i++) {
            if (ACCESSORIES[i].equals(name)) {
                acc = i;
                return;
            }
        }
        throw new IllegalArgumentException("Unknown grid object: " + name);
    }

    public void setFill(int fill) {
        if (fill < 0 || fill >= FILLS.length) {
            throw new IllegalArgumentException("Invalid fill: " + fill);
        }
        this.fill = fill;
    }

    public void setAcc(int acc) {
        if (acc < 0 || acc >= ACCESSORIES.length) {
            throw new IllegalArgumentException("Invalid accessory: " + acc);
        }
        this.acc = acc;
    }

    public String getName() {
        if (acc != 0) {
            return ACCESSORIES[acc];
        }
        return FILLS[fill];
    }

    public void drawMe(Graphics g, int x, int y) {
        if (fill != 0) {
            g.setColor(COLORS[fill]);
            g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
        }
        if (acc == 1) {
            g.setColor(COLORS[2]);
            g.fillRect(x + 8, y + 10, 4, 8);
            g.setColor(LEAVES);
            g.fillOval(x + 3, y + 1, 14, 13);
        } else if (acc == 2) {
            g.setColor(Color.DARK_GRAY);
            g.fillOval(x + 2, y + 6, 16, 11);
            g.setColor(Color.GRAY);
            g.fillOval(x + 4, y + 7, 10, 6);
        }
    }
}
