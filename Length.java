
import java.util.Scanner;

class Length {
    int mm, cm;

    // Default constructor
    Length() {
        mm = 0;
        cm = 0;
    }

    // Parameterized constructor
    Length(int cm, int mm) {
        this.cm = cm;
        this.mm = mm;
        normalize();
    }

    // Normalize the length
    void normalize() {
        cm = cm + mm / 10;
        mm = mm % 10;
    }

    // Accept length from user
    void accept(Scanner sc) {
        System.out.print("Enter centimetres: ");
        cm = sc.nextInt();

        System.out.print("Enter millimetres: ");
        mm = sc.nextInt();

        normalize();
    }

    // Add two Length objects
    Length add(Length l) {
        int totalCm = this.cm + l.cm;
        int totalMm = this.mm + l.mm;

        return new Length(totalCm, totalMm);
    }

    // Display length
    void display() {
        System.out.println(cm + " cm " + mm + " mm");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Length l1 = new Length();
        Length l2 = new Length();

        System.out.println("Enter first length:");
        l1.accept(sc);

        System.out.println("Enter second length:");
        l2.accept(sc);

        Length result = l1.add(l2);

        System.out.print("First length: ");
        l1.display();

        System.out.print("Second length: ");
        l2.display();

        System.out.print("Total length: ");
        result.display();

        sc.close();
    }
}
