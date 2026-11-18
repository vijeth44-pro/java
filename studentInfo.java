import java.util.Scanner;

class student {
    String USN;
    String NAME;


    void accept() {
        Scanner sc=new Scanner(System.in);
        System.out.println(" Enter the USN of the Student:");
        USN = sc.nextLine();
        System.out.println(" Enter the name of the Student:");
        NAME = sc.nextLine();
    }

    void display() {
        System.out.println("\tUSN:" + USN);
        System.out.println("\tNAME:" + NAME);
    }
}

public class studentInfo {
    public static void main(String args[]) {
        int n;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number of students:");
        n = sc.nextInt();
        sc.nextLine(); 

        student[] s = new student[n];
        
        for (int i = 0; i < n; i++) {
            System.out.println("Enter the Details of student " + (i + 1));
            s[i] = new student();
            s[i].accept(); 
        }
        
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1));
            s[i].display();
        }
        
        sc.close();
    }
}