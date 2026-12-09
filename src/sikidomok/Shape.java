package sikidomok;

/**
 * Középpontjának koordinátáival és (oldala/sugara) hosszúságával definiált általános síkidom.
 * Belső logika: Terület és Kerület számítás (a származtatott osztályokban), az utóbbi kettő különbsége.
 */

public abstract class Shape {

    protected double x;

    protected double y;

    protected double length;


    protected Shape(double x, double y, double length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be positive");
        }
        this.x = x;
        this.y = y;
        this.length = length;
    }

    public abstract double area();

    public abstract double perimeter();

    public abstract String name();


    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getLength() {
        return length;
    }

    @Override
    public String toString() {
        return String.format( "%s (centre: (%.2f; %.2f),length: %.2f, area: %.4f, perimeter: %.4f)",
                name(), x, y, length, area(), perimeter());
    }

    /**
     * Terület és Kerület különbsége
     * @return |terület - kerület| (abszolút érték)
     */
    public double difference(){
        return Math.abs(area() - perimeter());
    }



}
