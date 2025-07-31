class Employee{
    protected String name;

    public Employee(String name){
        this.name = name;
    }

    public void calculateSalary(){
        System.out.println("Salary");
    }
}

class FullTimeEmployee extends Employee{
    private double monthlySalary;

    public FullTimeEmployee(String name, double monthlySalary){
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public void calculateSalary(){
        System.out.println("Full-Time Employee: " + name);
        System.out.println("Monthly Salary: Rs." + monthlySalary);
    }
}

class PartTimeEmployee extends Employee{
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, double hourlyRate, int hoursWorked){
        super(name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public void calculateSalary(){
        double total = hourlyRate * hoursWorked;
        System.out.println("Part-Time Employee: " + name);
        System.out.println("Hourly Rate: Rs." + hourlyRate);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Total Salary: Rs." + total);
    }
}

public class EmployeeManagement{
    public static void main(String[] args){
        FullTimeEmployee emp1 = new FullTimeEmployee("Alice", 50000);
        PartTimeEmployee emp2 = new PartTimeEmployee("Bob", 300, 40);

        emp1.calculateSalary();
        System.out.println();
        emp2.calculateSalary();
    }
}
