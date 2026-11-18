import java.util.Scanner;

class InvalidAgeException extends Exception{
    InvalidAgeException(String message){
        super(message);
    }
}

class Applicant{
    void checkAge(int age) throws InvalidAgeException{
        if (age <18)
            throw new InvalidAgeException("Age how man you can enter less then 18");
        System.out.println("Age accepted");  
    }
}

class AgeException{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        Applicant a = new Applicant();
        System.out.println("Enter Age:");
        int age = sc.nextInt();
        try{
            a.checkAge(age);
        }catch(InvalidAgeException e){
            System.out.println("Error:" + e.getMessage());
        }
    }
}