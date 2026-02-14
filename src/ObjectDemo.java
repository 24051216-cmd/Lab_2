import java.util.Scanner;

class ObjectCounter {

    static int count = 0;   // static variable to count objects

    // Constructor
    ObjectCounter() {
        count++;
    }
}

public class ObjectDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of objects to create: ");
        int n = sc.nextInt();

        // Create n objects
        for (int i = 0; i < n; i++) {
            new ObjectCounter();
        }

        System.out.println("No of objects created = " + ObjectCounter.count);
    }
}
