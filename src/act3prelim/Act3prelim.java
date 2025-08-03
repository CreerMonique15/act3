
package act3prelim;

import java.util.Scanner;

public class Act3prelim {

    public static void main(String[] args) {
        // Instance 1
        try (Scanner scanner = new Scanner(System.in)) {
            // Instance 1
            System.out.println("//instance 1");
            System.out.print("Enter a number: ");
            int num1 = scanner.nextInt();
            checkNumber(num1);
            
            // Instance 2
            System.out.println("\n//instance 2");
            System.out.print("Enter a number: ");
            int num2 = scanner.nextInt();
            checkNumber(num2);
            
            // Instance 1 again
            System.out.println("\n//instance 1");
            System.out.print("Enter a number: ");
            int num3 = scanner.nextInt();
            checkNumber(num3);
        }
    }

    public static void checkNumber(int number) {
        if (number == 0) {
            System.out.println("Inputted number Zero");
        } else if (number % 2 == 0) {
            System.out.println("Inputted number is even");
        } else {
            System.out.println("Inputted number is odd");
        }
    }
}