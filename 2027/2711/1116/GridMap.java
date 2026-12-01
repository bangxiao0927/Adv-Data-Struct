import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JPanel;

public class GridMap extends JPanel {
    private static final int SIDE = 10;
  
    private MyHashTable<Location, GridObject> grid;

    public GridMap() {
        grid = new MyHashTable<Location, GridObject>();
        int pixels = SIDE * GridObject.TILE_SIZE;
      
        setPreferredSize(new Dimension(pixels, pixels));

        for (int row = 0; row < SIDE; row++) {
            for (int col = 0; col < SIDE; col++) {
                Location key = new Location(row, col);
                int terrain = 0;
              
                if (row >= 3 && row <= 5 && col >= 3 && col <= 6) {
                    terrain = 4;
                } else if (row >= 2 && row <= 6 && col >= 2 && col <= 7) {
                    terrain = 3;
                } else if (row >= 7 && col <= 3) {
                    terrain = 2;
                } else {
                    terrain = 1;
                }
                grid.put(key, new GridObject(terrain, 0));
            }
        }

        grid.put(new Location(0, 1), new GridObject(1, 1));
        grid.put(new Location(1, 8), new GridObject(1, 1));
        grid.put(new Location(8, 6), new GridObject(1, 1));
        grid.put(new Location(7, 1), new GridObject(1, 2));
        grid.put(new Location(9, 3), new GridObject(1, 2));
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int row = 0; row < SIDE; row++) {
            for (int col = 0; col < SIDE; col++) {
              
                Location key = new Location(row, col);
                DLList<GridObject> objects = grid.get(key);
              
                int x = col * GridObject.TILE_SIZE;
                int y = row * GridObject.TILE_SIZE;
              
                for (int i = 0; i < objects.size(); i++) {
                    GridObject item = objects.get(i);
                    item.drawMe(g, x, y);
                }
            }
        }
    }
}
