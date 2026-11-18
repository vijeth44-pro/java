class Person {
    protected String name;
    protected int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Student extends Person {
    private int marks;
    Student(String name, int age, int marks) {
        super(name, age);
        this.marks = marks;
    }
    void displayStudent() {
        displayPerson();
        System.out.println("Marks: " + marks);
    }
}
class Main {
    public static void main(String[] args) {
        Student s = new Student("Anitha", 20, 85);
        Person p = new Student("Anitha", 20, 85);
        p.displayPerson();
        s.displayStudent();
    }
}