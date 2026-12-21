package Day1;

import java.util.Scanner;

class ClockAngle {
        static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            int hour = input.nextInt();
            int minute = input.nextInt();

            double hourAngle = (hour % 12) * 30 + minute * 0.5;
            double minuteAngle = minute * 6;

            double angle = Math.abs(hourAngle - minuteAngle);

            if (angle > 180) {
                angle = 360 - angle;
            }

            System.out.println("Smaller Hand Angle = " + angle + " degrees");
        }
    }

