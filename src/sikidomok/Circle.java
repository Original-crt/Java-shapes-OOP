package sikidomok;

/**
 * Kör (Származtatott síkidom)
 * különáll a többi, Szabályos Sokszög osztályból származtatott síkidomtól.
 */
public class Circle extends Shape {

    public Circle(double x, double y, double radius) {
        super(x, y, radius);
    }

    /**
     * Terület
     * @return pi * sugár^2
     */
    @Override
    public double area() {
        return Math.PI * length * length;
    }
    /**
     * Kerület
     * @return pi * sugár * 2
     */

    @Override
    public double perimeter() {
        return 2 * Math.PI * length;
    }

    @Override
    public String name() {
        return "Circle";
    }


}
