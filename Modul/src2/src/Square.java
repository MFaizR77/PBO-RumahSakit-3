public class Square extends Rectangle {

    // No-arg constructor
    public Square() {
        super(1.0, 1.0);
    }

    // Constructor with side
    public Square(double side) {
        super(side, side);
    }

    // Constructor with side, color, filled
    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    // Getter for side
    public double getSide() {
        return getWidth(); // width == length
    }

    // Setter for side
    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    // Override setWidth & setLength to keep square geometry
    @Override
    public void setWidth(double side) {
        setSide(side);
    }

    @Override
    public void setLength(double side) {
        setSide(side);
    }

    @Override
    public String toString() {
        return "A Square with side=" + getSide()
                + ", which is a subclass of " + super.toString();
    }
}
