import java.util.Scanner;

class Subtract {

    // Method 1: Two integers
    int subtract(int a, int b) {
        return a - b;
    }

    // Method 2: Three integers
    int subtract(int a, int b, int c) {
        return a - b - c;
    }

    // Method 3: Two double values
    double subtract(double a, double b) {
        return a - b;
    }
}

public class Overload {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Subtract obj = new Subtract();

        // Two integers
        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Result (int, int) = " + obj.subtract(a, b));

        // Three integers
        System.out.print("Enter three integers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        System.out.println("Result (int, int, int) = " + obj.subtract(x, y, z));

        // Two double values
        System.out.print("Enter two decimal numbers: ");
        double d1 = sc.nextDouble();
        double d2 = sc.nextDouble();
        System.out.println("Result (double, double) = " + obj.subtract(d1, d2));
    }
}

