// Spot.java içeriği buraya gelecek
public class Spot {
    public String type; // treasure, trap, empty, forward, backward
    public int index;
    public Spot next;

    public Spot(String type, int index) {
        this.type = type;
        this.index = index;
        this.next = null;
    }

    @Override
    public String toString() {
        return "[" + index + ": " + type + "]";
    }
}
