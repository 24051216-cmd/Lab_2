import java.util.Scanner;

class Student {

    int roll;
    String name;
    double cgpa;

    // Method to read student details
    void read() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        roll = sc.nextInt();
        sc.nextLine();   // clear buffer

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter CGPA: ");
        cgpa = sc.nextDouble();
    }

    // Method to display student details
    void display() {
        System.out.println("Roll No: " + roll);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + cgpa);
        System.out.println("---------------------");
    }
}

public class StudentMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] s = new Student[n];

        // Input
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Student " + (i + 1));
            s[i] = new Student();
            s[i].read();
        }

        // Display
        System.out.println("\n--- Student Details ---");
        for (int i = 0; i < n; i++) {
            s[i].display();
        }

        // Find lowest CGPA
        double min = s[0].cgpa;
        String lowestName = s[0].name;

        for (int i = 1; i < n; i++) {
            if (s[i].cgpa < min) {
                min = s[i].cgpa;
                lowestName = s[i].name;
            }
        }

        System.out.println("Student with Lowest CGPA: " + lowestName);
    }
}
