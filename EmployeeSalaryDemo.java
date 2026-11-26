abstract class Employee{
    String name;

    Employee(String name){
        this.name=name;
    }
    abstract double calculateSalary();
    }

class PermanentEmployee extends Employee{
    double fixedSalary;
    PermanentEmployee(String name,double fixedSalary){
        super(name);
        this.fixedSalary = fixedSalary;
    }
    @Override
    double calculateSalary(){
        return fixedSalary;
    }
}


class ContractEmployee extends Employee{
    int hoursWorked;
    double hourlyRate;
    ContractEmployee(String name,int hoursworked,double hourlyRate){
        super(name);
        this.hoursWorked=hoursworked;
        this.hourlyRate=hourlyRate;
    }
    @Override
    double calculateSalary(){
        return hoursWorked*hourlyRate;
    }
} 


public class EmployeeSalaryDemo {
    public static void main(String[] args) {
        Employee emp;
        emp = new PermanentEmployee("vijeth",50000);
        System.out.println("pmes"+emp.calculateSalary());

        emp = new ContractEmployee("mithun", 10, 250);
        System.out.println("cmes"+emp.calculateSalary());
    }
}
