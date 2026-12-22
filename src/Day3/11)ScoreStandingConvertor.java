package Day3;

import java.util.Scanner;

class ScoreStandingConvertor {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three subject marks: ");

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        ScoreConvertor(m1, m2, m3);

    }
        static void ScoreConvertor(int m1, int m2, int m3) {
            double percentage = (m1 + m2 + m3) / 3.0;

            double score = percentage / 10.0;

            String standing;

            if (m1 < 40 || m2 < 40 || m3 < 40) {
                standing = "Fail";
            }
            else if (score >= 8.5 &&
                    m1 >= 50 && m2 >= 50 && m3 >= 50) {
                standing = "First Division with Distinction";
            }
            else if (score >= 6.0) {
                standing = "First Division";
            }
            else if (score >= 4.0) {
                standing = "Pass";
            }
            else {
                standing = "Fail";
            }

            System.out.println("Percentage: " + percentage + "%");
            System.out.println("10-point Score: " + score);
            System.out.println("Ending Standing: " + standing);

        }
    }


