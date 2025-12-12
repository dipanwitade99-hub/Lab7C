import java.awt.Point;
import java.util.ArrayList;

public class Ship {
    private ArrayList<Point> cells;
    private int hits;

    public Ship(ArrayList<Point> cells) {
        this.cells = cells;
        this.hits = 0;
    }

    public boolean isHit(Point p) {
        for (Point c : cells) {
            if (c.equals(p)) {
                hits++;
                return true;
            }
        }
        return false;
    }

    public boolean isSunk() {
        return hits >= cells.size();
    }

    public ArrayList<Point> getCells() {
        return cells;
    }
}
