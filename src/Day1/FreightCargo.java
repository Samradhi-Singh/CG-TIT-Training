package Day1;

import java.util.Scanner;

class FreightCargo {
    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your zone: ");
        char zone = input.next().charAt(0);

        System.out.print("Enter the weight: ");
        double weight = input.nextDouble();

        System.out.print("Enter if hazardous(True/False): ");
        boolean hazard = input.nextBoolean();

        System.out.print("Enter if priority Delivery(True/False): ");
        boolean priority = input.nextBoolean();

        double BaseCharge = 0;
        double heavyFee =0;
        int hazardFee = 0;
        double priorityTotal =0;
        if(zone == 'N'){
          BaseCharge = weight * 12;
        }
        else if(zone == 'S'){
            BaseCharge = weight * 15;
        }
        else if(zone == 'E'){
            BaseCharge = weight * 18;
        }
        else if(zone == 'W'){
            BaseCharge = weight * 14;
        }
        else{
            System.out.println("Invalid Zone");
        }

        if(weight>50){
            heavyFee = BaseCharge * 0.10;
        }

        if(hazard){
            hazardFee =500;
        }

        if(priority){
            priorityTotal = (BaseCharge + heavyFee + hazardFee) * 1.25;
        }

        System.out.println("Zone Base Charge: Rs " + BaseCharge);
        System.out.println("Heavy Fee: Rs " + heavyFee);
        System.out.println("Hazard Escort Fee: Rs " + hazardFee);
        System.out.println("Priority Total: Rs " + priorityTotal);
    }
}
