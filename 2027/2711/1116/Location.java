<<<<<<< HEAD
public class Location {
    private int x, y;
    
    public Location(int x, int y) {
        if (x < 0 || x > 9) {
            throw new IllegalArgumentException("Invalid x in Location(int, int)");
        }
        if (y < 0 || y > 9) {
            throw new IllegalArgumentException("Invalid y in Location(int, int)");
        }
        
        this.x = x;
        this.y = y;
    }

    public Location(int location) {
        if (location < 0 || location > 99) {
            throw new IllegalArgumentException("Invalid location in Location(int)");
        }
        
        x = location % 10;
        y = location / 10;
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int[] getLocation() {
        int[] rtrn = new int[2];
        rtrn[0] = x;
        rtrn[1] = y;

        return rtrn;
=======
public final class Location {
    private final int row;
    private final int column;

    public Location(int row, int column) {
        this.row = row;
        this.column = column;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Location)) return false;
      
        Location location = (Location) other;
      
        return row == location.row && column == location.column;
>>>>>>> 2fcadae (Implement Grid Map and Decision Tree functionality with GUI for school podcast recording spot prediction)
    }

    @Override
    public int hashCode() {
<<<<<<< HEAD
        return x + (10 * y);
=======
        return row * 10 + column;
>>>>>>> 2fcadae (Implement Grid Map and Decision Tree functionality with GUI for school podcast recording spot prediction)
    }
}
