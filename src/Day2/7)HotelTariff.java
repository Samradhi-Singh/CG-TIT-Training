package Day2;

import java.util.Scanner;

class HotelTariff {
    static void main() {
        Scanner input = new Scanner(System.in);
        char room = input.next().charAt(0);
        int nights = input.nextInt();
        boolean peakSeason = input.nextBoolean();
        boolean weekend = input.nextBoolean();
        boolean breakfast = input.nextBoolean();

        int baseRate = 0;
        double oneNight=0;

        switch(room){
            case 'S' :
                baseRate=2500;  //'S'
                break;
            case 'D' :
                baseRate=4000;  //'D'
                break;
            case 'U' :
                baseRate=7000;  //'U'
                break;
            default:
                System.out.println("Invalid");
        }

        if(peakSeason){
            oneNight = baseRate + baseRate * 0.25;
        }

        if(weekend){
            oneNight = oneNight + 500;
        }

        if(breakfast){
            oneNight = oneNight + 350;
        }

        double total = oneNight * nights;
        System.out.println("Nightly Rate: " + oneNight);
        System.out.println(nights + "-Night Total: " + total);

    }
}
