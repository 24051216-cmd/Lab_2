import java.util.Scanner;

class RectangleConst {

    double length, breadth;

    // Default constructor
    RectangleConst() {
        length = 0;
        breadth = 0;
        System.out.println("Default Constructor Called");
    }

    // Parameterized constructor
    RectangleConst(double l, double b) {
        length = l;
        breadth = b;
        System.out.println("Parameterized Constructor Called");
    }

    double area() {
        return length * breadth;
    }
}

public class Constructor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Default constructor object
        RectangleConst r1 = new RectangleConst();
        System.out.println("Area using default constructor = " + r1.area());

        // User input
        System.out.print("\nEnter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter breadth: ");
        double b = sc.nextDouble();

        // Parameterized constructor object
        RectangleConst r2 = new RectangleConst(l, b);
        System.out.println("Area using parameterized constructor = " + r2.area());
    }
}
