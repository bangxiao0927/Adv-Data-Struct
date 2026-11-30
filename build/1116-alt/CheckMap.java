import java.awt.*;
import java.awt.image.BufferedImage;
public class CheckMap {
    public static void main(String[] args) {
        GridMap map = new GridMap();
        map.setSize(map.getPreferredSize());
        BufferedImage image = new BufferedImage(map.getWidth(), map.getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();
        map.paint(g);
        g.dispose();
        int tile = GridObject.TILE_SIZE;
        if (image.getRGB(4 * tile, 3 * tile) != Color.BLUE.getRGB()) throw new AssertionError("Lake");
        if (image.getRGB(tile + 10, 8) == image.getRGB(tile, 0)) throw new AssertionError("Tree");
        if (image.getRGB(tile + 10, 7 * tile + 10) == image.getRGB(tile, 7 * tile)) throw new AssertionError("Boulder");
        System.out.println("Map rendered: lake, tree and boulder verified.");
    }
}
