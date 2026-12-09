import sikidomok.*;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Teszt {
    @Test
    void oneInput() {
        ArrayList<Shape> list = new ArrayList<>();
        list.add(new Circle(0,0,2));
        assertSame(list.getFirst(), Main.minDifference(list));
    }
    @Test
    void simpleInput() throws IOException {
        ArrayList<Shape> list = Main.loadFile("input.txt");
        assertSame(list.get(1), Main.minDifference(list));
    }

    @Test
    void negativeXYInput() throws IOException {
        ArrayList<Shape> list = Main.loadFile("input1.txt");
        assertSame(list.get(2), Main.minDifference(list));
    }

    @Test
    void equalDifference() throws IOException {                         //Must return with first
        ArrayList<Shape> list = Main.loadFile("input2.txt");
        assertSame(list.getFirst(), Main.minDifference(list));
    }
}