package ques3;


abstract class Employees {
    private String Id;
    private String Name;

    Employees(String Id,String Name){
        this.Name = Name;
        this.Id= Id;
    }
    public String getId(){
        return Id;
    }
    public String getName(){
        return Name;
    }
    void Display(){
        System.out.println("Employee Id = "+Id);
        System.out.println("Employee Name = " + Name);
    }
    public abstract double CalculateSalary();
}

class FullTimeEmployees extends Employees{

    private double salary;

    FullTimeEmployees(String Id,String Name,double salary){
        super(Id,Name);
        this.salary = salary;
    }

    @Override
    public double CalculateSalary() {

        return salary;
    }
}

class PartTimeEmployees extends Employees{

    private float hours;

    PartTimeEmployees(String Id,String Name,float hours){
        super(Id,Name);
        this.hours = hours;
    }

    @Override
    public double CalculateSalary() {
        return hours * 100;
    }
}

class ContractEmployee extends Employees{

    private float ContractAmount;

    ContractEmployee(String Id,String Name,float contractAmount){
        super(Id,Name);
        this.ContractAmount= contractAmount;
    }

    @Override
    public double CalculateSalary() {

        return ContractAmount;
    }

}

public class employeesalary {
    public static void main(String[] args) {

        Employees e1 = new FullTimeEmployees("a002","dani",30000d);
        Employees e2 = new PartTimeEmployees("b002","vino",25);
        Employees e3 = new ContractEmployee("c002","thanu",80000f);

        System.out.println();

        e1.Display();
        System.out.println("Full time Employee monthly salary = "+e1.CalculateSalary());

        System.out.println();
        e2.Display();
        System.out.println("part time employee salary = "+e2.CalculateSalary());

        System.out.println();
        e3.Display();
        System.out.println("contract employee salary = "+e3.CalculateSalary());
    }
}
