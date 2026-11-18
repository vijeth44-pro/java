class Pen{
    String color;
    String type;//gel ,ball

    public void write(){ //function
        System.out.println("Writing something");
    }
    
    public void printColor(){
        System.out.println(this.color);
    }
}

class Student{

    String Name;
    int rollno;


    public void printName(){
        System.out.println(this.Name);
    }

}

public class demo{
public static void main(String args[]) {
    Pen pen1 = new Pen();
    pen1.color = "blue";
    pen1.type = "gel";
    pen1.write();

    Pen pen2 = new Pen();
    pen2.color = "black";

    pen1.printColor();
    pen2.printColor();

    Student student1 = new Student();
    student1.Name = "vijeth";
    student1.printName();
}
}