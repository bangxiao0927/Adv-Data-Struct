import java.awt.Graphics;
import java.awt.Color;

public class GridObject {
    // fill: 0 is null, 1 is grass, 2 is dirt, 3 is sand, 4 is water
    // acc(essory): 0 is null, 1 is tree, 2 is boulder
    private int fill, acc;

    private Color[] fills;
    
    private static final WIDTH = 20;
    private static final HEIGHT = 20;

    public GridObject() {
        fills = new Color[4];
        fills[0] = Color.WHITE;
        fills[1] = Color.GREEN;
        fills[2] = Color.BROWN;
        fills[3] = Color.YELLOW;
        
        fill = 0;
        acc = 0;
    }
    public GridObject(int fill) {
        if (fill < 0 || fill > 4) {
            throw new IllegalArgumentException("Invalid fill in GridObject(int)");
        }
        this.fill = fill;
        acc = 0;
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
        
    }
}
