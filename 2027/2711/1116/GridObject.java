import java.awt.Graphics;
import java.awt.Color;

public class GridObject {
    public static final int TILE_SIZE = 20;
    private String name;

    public GridObject(String name) {
        this.name = name;
    }

    public void drawMe(Graphics g, int x, int y) {
        if (name.equals("tree")) {
            g.setColor(new Color(139, 69, 19));
            g.fillRect(x + 8, y + 10, 4, 10);
            g.setColor(Color.GREEN);
            g.fillOval(x + 3, y + 1, 14, 14);
        } else if (name.equals("boulder")) {
            g.setColor(Color.GRAY);
            g.fillOval(x + 5, y + 5, 10, 10);
        } else {
            if (name.equals("grass")) {
                g.setColor(new Color(0, 128, 0));
            } else if (name.equals("dirt")) {
                g.setColor(new Color(139, 69, 19));
            } else if (name.equals("sand")) {
                g.setColor(Color.YELLOW);
            } else if (name.equals("water")) {
                g.setColor(Color.BLUE);
            } else {
                throw new IllegalArgumentException("Unknown terrain: " + name);
            }
            g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
        }
    }
}
