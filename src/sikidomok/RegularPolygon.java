package sikidomok;

/**
 * A síkidomok specifikusabb esete a szabályos sokszög, a shape absztrakt osztályból származtatva.
 * Szülője az összes sokszögnek, definiálja azok adatainak kerület képletét.
 * A terület számítást külön definiáljuk a származtatott osztályaiban.
 */

public abstract class RegularPolygon extends Shape {

    private final int sides;

    public RegularPolygon(double x, double y, double side, int sides) {
        super(x, y, side);
        this.sides = sides;
    }

    /**
     * Kerület
     * @return oldalak száma * oldalhossz
     */
    @Override
    public double perimeter() {
        return sides * length;
    }

    public int getSides() {
        return sides;
    }
}