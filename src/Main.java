import sikidomok.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;


public class Main {

    /**
     * Beolvassa a megadott input file tartalmát és a benne definiált sikidomokat listába foglalja
     * @param fileName a bemeneti file neve
     * @return visszaadja a feldogozott siidomok listáját
     * @throws IOException Hibát jelez ha a file nem található
     */
    public static ArrayList<Shape> loadFile(String fileName) throws IOException {


        ArrayList<Shape> shapeList = new ArrayList<>();


        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            int j = 0;
            try {
                j = Integer.parseInt(reader.readLine().trim());

            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("File format error");
            }

            if (j < 1){
                throw new IllegalArgumentException("Illegal number of arguments");
            }

            for (int i = 0; i < j; i++) {

                String[] parts = reader.readLine().trim().split(" ");
                if (parts.length != 4){
                    throw new IllegalArgumentException(String.format("Missing data in line: %d",i + 2));
                }
                String shapeType = parts[0];
                double x;
                double y;
                double length;
                try {

                    x = Double.parseDouble(parts[1]);
                    y = Double.parseDouble(parts[2]);
                    length = Math.abs(Double.parseDouble(parts[3])); //Engedélyezett negatív hossz is
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Wrong format in line: " + (i + 2));
                }

                if (length == 0) {
                    throw new IllegalArgumentException("Length can't be 0");
                }

                switch (shapeType) {
                    case "C":
                        shapeList.add(new Circle(x, y, length));
                        break;
                    case "T":
                        shapeList.add(new Triangle(x, y, length));
                        break;
                    case "S":
                        shapeList.add(new Square(x, y, length));
                        break;
                    case "H":
                        shapeList.add(new Hexagon(x, y, length));
                        break;
                    default:
                        break;
                }
            }
        } catch (NullPointerException e) {
            throw new IllegalArgumentException("File missing data");
        }

        if (shapeList.isEmpty()) {
            throw new IllegalArgumentException("File has no valid shapes");
        }
        return shapeList;

    }

    /**
     * Végig iterál a sikidomok listáján és megkeresi a sablon alapján a minimális (terület,kerület) különbségű sikidomot
     * @param shapeList A sikidomok listája
     * @return A minimális különbséggel rendelkező síkidom
     */
    public static Shape minDifference(ArrayList<Shape> shapeList) {

        double minDist = shapeList.getFirst().difference();
        //int minInd = 0;
        Shape minShape = shapeList.get(0);

        for(Shape shape : shapeList) {

            if (shape.difference() < minDist) {
                minDist = shape.difference();
                minShape = shape;

            }
        }
        return minShape;
    }


    public void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("File name: ");
        String fileName = scanner.nextLine().trim();

        ArrayList<Shape> shapeList = new ArrayList<>();
        try {

            shapeList = loadFile(fileName);
        } catch (IOException e){
            System.out.println("File does not exists");
            System.exit(1);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

            System.exit(1);
        }

        System.out.println(minDifference(shapeList).toString());

    }
}