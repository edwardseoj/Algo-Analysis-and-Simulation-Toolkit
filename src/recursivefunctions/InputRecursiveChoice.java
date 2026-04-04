package recursivefunctions;

import java.util.Scanner;

public class InputRecursiveChoice {
    public void inputRecursiveFunctionChoice(Scanner scan){

        // input
        int choice;

        do {
            System.out.println("=======RECURSIVE FUNCTION SIMULATION=======");
            System.out.println("1. Factorial");
            System.out.println("2. Fibonacci");
            System.out.println("3. Tower of Hanoi");
            System.out.println("4. Exit");
            System.out.println("Enter your choice: ");
            choice = scan.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter n: ");
                    int n1 = scan.nextInt();
                    System.out.println("factorial(" + n1 + ")");
                    System.out.println("Result = " + RecursiveFunction.factorial(n1));
                    break;

                case 2:
                    System.out.println("Enter n: ");
                    int n2 = scan.nextInt();
                    System.out.println("fibonacci(" + n2 + ")");
                    System.out.println("Result = " + RecursiveFunction.fibonacci(n2));
                    break;

                case 3:
                    System.out.println("Enter the number of disks: ");
                    int disks = scan.nextInt();
                    System.out.println("Tower of Hanoi with " + disks + " disks: ");
                    RecursiveFunction.hanoi(disks, 'A', 'B', 'C');

                case 4:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try Again");

            }
        } while (choice != 4);

        scan.close();
    }
}
