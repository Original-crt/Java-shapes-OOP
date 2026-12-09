package sikidomok;

/**
 * Hatszög (Származtatott síkidom)
 */
public class Hexagon extends RegularPolygon {

    public Hexagon(double x, double y, double side) {
        super(x, y, side, 6);
    }

    /**
     * Terület
     * @return 3 * gyök(3) / 2 * oldalhossz^2
     */
    @Override
    public double area() {
        return 3 * Math.sqrt(3) / 2 * length * length;
    }


    @Override
    public String name() {
        return "hexagon";
    }
}
