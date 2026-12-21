package Day2;

import java.util.Scanner;

class OverlapRectangleChecker {
    static void main() {
                Scanner input = new Scanner(System.in);
                int x1 = input.nextInt();
                int y1 = input.nextInt();
                int x2 = input.nextInt();
                int y2 = input.nextInt();

                int x3 = input.nextInt();
                int y3 = input.nextInt();
                int x4 = input.nextInt();
                int y4 = input.nextInt();

                int width = Math.min(x2, x4) - Math.max(x1, x3);
                int height = Math.min(y2, y4) - Math.max(y1, y3);

                if (width > 0 && height > 0) {
                    int area = width * height;
                    System.out.println("Zones Overlap: Yes");
                    System.out.println("Overlap Area: " + area + " sq.m");

                } else {
                    System.out.println("Zones Overlap: No");
                    System.out.println("Overlap Area: 0 sq.m");
            }
        }

    }

