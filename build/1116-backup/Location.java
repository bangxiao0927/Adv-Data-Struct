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
    }

    @Override
    public int hashCode() {
        return row * 10 + column;
    }
}
