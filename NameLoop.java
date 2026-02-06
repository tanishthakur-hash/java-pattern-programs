/*
 Author: Tanish
 Project: Star Name Pattern
 Description:
 Prints a large name pattern using '*' symbols.
 Focus: Logical thinking, nested loops, reusable methods.
*/

public class NameLoop {

    // Prints given number of spaces
    static void printSpace(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(" ");
        }
    }

    // Prints given number of stars
    static void printStar(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print("*");
        }
    }

    public static void main(String[] args) {

        int height = 10;      // total rows
        int width  = 20;      // letter width
        int stroke = 2;       // thickness of stars

        int mid = width / 2;  // center position

        for (int row = 1; row <= height; row++) {

            /* ===== LETTER 1 ===== */
            for (int col = 1; col <= width; col++) {
                if (row <= 2 || col == mid || col == mid + 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            /* ===== LETTER 2 ===== */
            printSpace(height - row);
            printStar(stroke);

            int spread = row * 2;
            for (int j = 1; j <= spread; j++) {
                if (spread == 10 || spread == 12) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            printStar(stroke);

            /* ===== LETTER 3 ===== */
            printSpace(height - row);
            printStar(stroke);
            printSpace(row);
            printStar(stroke);

            /* ===== LETTER 4 ===== */
            printSpace(height - row);
            printStar(stroke);
            printSpace(stroke);

            for (int col = 1; col <= width; col++) {
                if (row <= 2 || row >= height - 1 || col == mid || col == mid + 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            /* ===== LETTER 5 ===== */
            printSpace(stroke);
            for (int col = 1; col <= width; col++) {
                if (row == 1 || row == 2 || row == 5 || row == 6 || row >= 9) {
                    System.out.print("*");
                } else if ((row == 3 || row == 4) && col <= 2) {
                    System.out.print("*");
                } else if ((row == 7 || row == 8) && col >= width - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            /* ===== LETTER 6 ===== */
            printSpace(stroke);
            for (int col = 1; col <= width; col++) {
                if (row == 5 || row == 6 || col <= 2 || col >= width - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
