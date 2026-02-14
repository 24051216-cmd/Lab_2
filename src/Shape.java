import java.util.Scanner;

// Box class
class Box {

    double length, width, height;

    // Constructor to initialize values
    Box(double l, double w, double h) {
        length = l;
        width = w;
        height = h;
    }

    // Method to calculate volume
    double volume() {
        return length * width * height;
    }
}

// Application class
public class Shape {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter width: ");
        double w = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        // Create object of Box
        Box b = new Box(l, w, h);

        System.out.println("Volume = " + b.volume());
    }
}
