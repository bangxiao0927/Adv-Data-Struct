import java.awt.Graphics;
import java.awt.Color;

public class GridObject {
    // fill: 0 is null, 1 is grass, 2 is dirt, 3 is sand, 4 is water
    // acc(essory): 0 is null, 1 is tree, 2 is boulder
    private int fill, acc;

    private Color[] fills;

    // have tile size be multiples of 20
    public static final int TILE_SIZE = 20;

    public GridObject() {
        fill = 0;
        acc = 0;
        makeFills();
    }
    public GridObject(int fill) {
        if (fill < 0 || fill > 4) {
            throw new IllegalArgumentException("Invalid fill in GridObject(int)");
        }
        this.fill = fill;
        acc = 0;
        makeFills();
    }
    public GridObject(int fill, int acc) {
        if (fill < 0 || fill > 4) {
            throw new IllegalArgumentException("Invalid fill in GridObject(int, int)");
        }
        if (acc < 0 || acc > 2) {
            throw new IllegalArgumentException("Invalid fill in GridObject(int, int)");
        }
        this.fill = fill;
        this.acc = acc;
        makeFills();
    }

    private void makeFills() {
        fills = new Color[5];
        fills[0] = Color.WHITE;
        fills[1] = new Color(0, 128, 0);
        fills[2] = new Color(139, 69, 19);
        fills[3] = Color.YELLOW;
        fills[4] = Color.BLUE;
    }

    public void setFill(int fill) {
        if (fill < 0 || fill > 4) {
            throw new IllegalArgumentException("Invalid fill in GridObject.setFill(int)");
        }
        this.fill = fill;
    }
    public void setAcc(int acc) {
        if (acc < 0 || acc > 2) {
            throw new IllegalArgumentException("Invalid acc in GridObject.setAcc(int)");
        }
        this.acc = acc;
    }

    public void drawMe(Graphics g, int x, int y) {
        g.setColor(fills[fill]);
        g.drawRect(x, y, TILE_SIZE, TILE_SIZE);
        if (fill != 0) {
            if (acc == 1) {
                g.setColor(new Color(139, 69, 19));
                g.drawRect(x + (2 * TILE_SIZE / 5), y + (2 * TILE_SIZE / 5), TILE_SIZE / 5, 3 * TILE_SIZE / 5);
                g.setColor(Color.GREEN);
                g.drawOval(x, y + (3 * TILE_SIZE / 10), 2 * TILE_SIZE / 5, 2 * TILE_SIZE / 5);
                g.drawOval(x + (TILE_SIZE / 5), y + (3 * TILE_SIZE / 10), TILE_SIZE / 5, TILE_SIZE / 5);
                g.drawOval(x + (3 * TILE_SIZE / 5), y + (3 * TILE_SIZE / 10), TILE_SIZE / 5, TILE_SIZE / 5);
            } else if (acc == 2) {
                g.setColor(Color.GRAY);
                g.drawOval(x + (TILE_SIZE / 4), y + (TILE_SIZE / 4), TILE_SIZE / 2, TILE_SIZE / 2);
                g.drawOval(x + (3 * TILE_SIZE / 4), y + (TILE_SIZE / 4), (3 * TILE_SIZE / 20), (3 * TILE_SIZE / 20));
            }
        }
    }
}
