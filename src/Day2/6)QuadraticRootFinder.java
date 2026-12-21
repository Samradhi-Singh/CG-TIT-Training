package Day2;

import java.util.Scanner;

class QuadraticRootFinder {
    static void main() {
        Scanner input = new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
        int c=input.nextInt();

        if(a==0){
            System.out.println("Not a Quadratic Equation");
            return;
        }

        double D = b*b - 4*a*c;
        if(D>0){
            System.out.println("Discriminant: " + D);
            System.out.println("Nature: Two Distinct Real Roots");
            double root1 = (-b + Math.sqrt(D)) /2*a;
            System.out.println("Root 1: " + root1);
            double root2 = (-b - Math.sqrt(D)) /2*a;
            System.out.println("Root 2: " + root2);
        }
        else if(D==0){
            System.out.println("Discriminant: " + D);
            System.out.println("Nature: Two Repeated Real Roots");
            double root = -b/(2*a);
            System.out.println("Root 1: " + root);
            System.out.println("Root 2: " + root);
        }
        else{
            System.out.println("Complex(No real roots)");
        }

    }
}

