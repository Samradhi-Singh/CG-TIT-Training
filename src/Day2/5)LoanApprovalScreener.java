package Day2;

import java.util.Scanner;

class LoanApprovalScreener {
    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your credit score:");
        int score = input.nextInt();

        System.out.print("Enter your annual income:");
        int income = input.nextInt();

        System.out.print("Enter your debt %:");
        int debt= input.nextInt();

        if(score<600){
            System.out.println("Rejected");
        }
        else if(score<=749 && debt<=35 && income>=400000){
            System.out.println("Approved(Standard 11.5%)");
        }
        else if(score>=750 && debt<=40){
            System.out.println("Approved(Prime 9.0%)");
        }
        else{
            System.out.println("Requires Manual Review");
        }
    }


}
