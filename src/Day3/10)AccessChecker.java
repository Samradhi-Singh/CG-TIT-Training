package Day3;

import java.util.Scanner;

class AccessChecker {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();
        Checker(code);
    }

    static void Checker(int code) {
            int view = 1;
            int edit = 2;
            int delete = 4;

            System.out.print("Code " + code + " -> ");

            System.out.print("View: ");
            System.out.print((code & view) != 0 ? "Yes" : "No");

            System.out.print(" | Edit: ");
            System.out.print((code & edit) != 0 ? "Yes" : "No");

            System.out.print(" | Delete: ");
            System.out.println((code & delete) != 0 ? "Yes" : "No");
        }
    }


