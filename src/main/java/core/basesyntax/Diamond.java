package core.basesyntax;

import java.io.PrintStream;

public class Diamond {

    public static void drawDiamond(int maxSize, PrintStream stream) {
        for (int row = 1; row <= maxSize; row++) {
            for (int space = 0; space < maxSize - row; space++) {
                stream.print(" ");
            }
            for (int star = 1; star <= row; star++) {
                stream.print(row == star ? "*" : "* ");
            }
            stream.println();
        }
        for (int rowInverse = maxSize - 1; rowInverse >= 1; rowInverse--) {
            for (int space = 0; space < maxSize - rowInverse; space++) {
                stream.print(" ");
            }
            for (int star = 1; star <= rowInverse; star++) {
                stream.print(rowInverse == star ? "*" : "* ");
            }
            stream.print(rowInverse == 1 ? "" : "\n");
        }
    }

    public static void main(String[] args) {
        drawDiamond(5, System.out);
    }
}
