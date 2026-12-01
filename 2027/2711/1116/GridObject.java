import java.awt.Graphics;
import java.awt.Color;

public class GridObject {
    // fill: 0 is null, 1 is grass, 2 is dirt, 3 is sand, 4 is water
    // acc(essory): 0 is null, 1 is tree, 2 is boulder
    private int fill, acc;

    private Color[] fills;

    // have width and height both be multiples of 20
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;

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
        fills = new Color[4];
        fills[0] = Color.WHITE;
        fills[1] = new Color(0, 128, 0);
        fills[2] = Color.BROWN;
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
        g.drawRect(x, y, WIDTH, HEIGHT);
        if (fill != 0) {
            if (acc == 1) {
                g.setColor(Color.BROWN);
                g.drawRect(x + (2 * WIDTH / 5), y + (2 * HEIGHT / 5), WIDTH / 5, 3 * HEIGHT / 5);
                g.setColor(Color.GREEN);
                g.drawOval(x, y + (3 * HEIGHT / 10), 2 * WIDTH / 5, 2 * HEIGHT / 5);
                g.drawOval(x + (WIDTH / 5), y + (3 * HEIGHT / 10), WIDTH / 5, WIDTH / 5);
                g.drawOval(x + (3 * WIDTH / 5), y + (3 * HEIGHT / 10), WIDTH / 5, WIDTH / 5);
            } else if (acc == 2) {
                g.setColor(Color.GRAY);
                g.drawOval(x + (WIDTH / 4), y + (HEIGHT / 4), WIDTH / 2, HEIGHT / 2);
                g.drawOval(x + (3 * WIDTH / 4), y + (HEIGHT / 4), (3 * WIDTH / 20), (3 * HEIGHT / 20));
            }
        }
    }
}
