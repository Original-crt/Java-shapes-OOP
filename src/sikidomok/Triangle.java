package sikidomok;

/**
 * Háromszög (Származtatott síkidom)
 */
public class Triangle extends RegularPolygon {

    public Triangle(double x, double y, double side) {
        super(x, y, side, 3);
    }

    /**
     * Terület
      * @return gyök(3) / 4 * oldalhossz^2
     */
    @Override
    public double area() {
        return Math.sqrt(3) / 4 * length * length;
    }

    @Override
    public String name() {
        return "Triangle";
    }
}
