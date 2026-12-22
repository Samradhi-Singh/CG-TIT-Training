package Day3;

import java.util.Scanner;

class ThermostatModeSelector {
    static void main() {
        Scanner input = new Scanner(System.in);
        char season = input.next().charAt(0);
        System.out.println("Enter Season: ");
        double temp = input.nextDouble();
        System.out.println("Enter Room Temp: ");
        ModeSelector(season , temp);
    }

    static void ModeSelector(char season , double temp){
        if(season == 'S'){
            if(temp < 23){
                System.out.println("Mode:Fan Only");
            }
            else if(temp <=28){
                System.out.println("Mode:Eco Cool");
            }
            else{
                System.out.println("Mode:High Cool");
            }
        } else if (season == 'W') {
            if(temp< 16){
                System.out.println("Mode:High Heat");
            }
            else if(temp<=22){
                System.out.println("Mode:Eco Heat");
            }
            else{
                System.out.println("Mode:Fan Only");
            }
        }
    }
}
