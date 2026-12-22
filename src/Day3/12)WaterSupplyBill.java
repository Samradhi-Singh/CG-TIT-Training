package Day3;

import java.util.Scanner;

class WaterSupplyBill {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage: ");
        int usage = sc.nextInt();
        BillCalculator(usage);
    }
        static void BillCalculator(int usage) {
            double charge = 0;
            double levy = 0;
            double total;

            if (usage <= 20) {
                charge = usage * 15;
            }
            else if (usage <= 50) {
                charge = (20 * 15) + (usage - 20) * 28;
            }
            else {
                charge = (20 * 15) + (30 * 28)
                        + (usage - 50) * 42;
            }

            if (usage < 15) {
                charge = charge - 100;
            }


            if (usage > 60) {
                levy = charge * 0.12;
            }

            total = charge + levy;

            System.out.println("Usage Charge: " + charge);
            System.out.println("Levy: " + levy);
            System.out.println("Total Bill: " +  total);

        }
    }


