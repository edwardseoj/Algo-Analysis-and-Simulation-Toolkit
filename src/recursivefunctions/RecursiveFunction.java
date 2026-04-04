package recursivefunctions;

public class RecursiveFunction {

    public static int factorial(int n) {
        if (n == 1) {
            System.out.println("--> 1");
            return 1;

        } else {
            System.out.println("--> " + n + " factorial" + (n - 1) + ")");
            int result;
            result = n * factorial(n - 1);
            return result;

        }
    }

    public static int fibonacci(int n) {
        if (n <= 1) {
            System.out.println("--> base case: " + n);
            return n;

        } else {
            System.out.println("--> fibonacci (" + (n - 1) + ") + fibonacci(" + (n - 2) + ")");
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void hanoi(int n, char source, char target, char auxilary) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + source + " to " + target);
        } else {
            hanoi(n - 1, source, auxilary, target);
            System.out.println("Move disk " + n + " from " + source + " to " + target);
            hanoi(n - 1, auxilary, target, source);
        }
    }
}