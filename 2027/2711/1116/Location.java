public class Location {
    private int x, y;
    
    public Location(int x, y) {
        this.x = x;
        this.y = y;
    }

    public Location(int loc) {
        if (loc > 99 || loc < 0) {
            
        } 
        x = loc % 10;
        y = loc / 10;
    }
}
