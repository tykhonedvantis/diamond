package core.basesyntax;

import java.io.PrintStream;

public class Diamond {

    public static void drawDiamond(int maxSize, PrintStream stream) {
        for (int row = 1, dir = 1; row > 0; row += dir) {
            for (int space = 0; space < maxSize - row; space++) {
                stream.print(" ");
            }
            for (int star = 1; star <= row; star++) {
                stream.print(row == star ? "*" : "* ");
            }
            stream.println();

            if (row == maxSize) {
                dir = -1;
            }
        }
    }

    public static void main(String[] args) {
        drawDiamond(5, System.out);
    }
}
