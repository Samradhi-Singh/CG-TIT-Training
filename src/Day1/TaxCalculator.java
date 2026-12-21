package Day1;

import java.util.Scanner;

class TaxCalculator {
    static void main() {
        Scanner input = new Scanner(System.in);
        double income = input.nextDouble();

        double BaseTax =0;
        if(income<=300000){
            BaseTax = 0;
        }
        else if(income<=700000){
            BaseTax = (income - 300000) * 0.05;
        }
        else if(income<=1200000){
            BaseTax = (400000 * 0.05) + (income-700000) * 0.10;
        }
        else{
            BaseTax = (400000 * 0.05) + (500000 * 0.10) + (income-1200000) * 0.15;
        }

        double cess = BaseTax * 0.04;
        double totalTax = BaseTax + cess;
        double net = income - totalTax;

        System.out.println("Base Tax: Rs " + BaseTax);
        System.out.println("cess: Rs " + cess);
        System.out.println("Total Tax: Rs " + totalTax);
        System.out.println("Net Take-home: Rs " + net);
    }
}
