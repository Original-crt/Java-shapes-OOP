package sikidomok;

/**
 * Négyszög (Származtatott síkidom)
 */
public class Square extends RegularPolygon {

    public Square(double x, double y, double side) {
        super(x, y, side, 4);
    }

    /**
     * Terület
     * @return oldalhossz^2
     */

    @Override
    public double area() {
        return length * length;
    }

    @Override
    public String name() {
        return "Square";
    }
}
