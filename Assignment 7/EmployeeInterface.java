public interface EmployeeInterface{
    
    public void calculateSalary();

    public static void main(String[] args) {
        FullTimeEmployee employee1 = new FullTimeEmployee();
        PartTimeEmployee employee2 = new PartTimeEmployee();
        
        employee1.salary = 10000;
        employee2.salary = 4000;

        employee1.calculateSalary();
        employee2.calculateSalary();
    }
}

class FullTimeEmployee implements EmployeeInterface{
    public double salary;
    @Override
    public void calculateSalary(){
        System.out.println("Salary for FullTime Employee is Rs." + salary);
    }
}

class PartTimeEmployee implements EmployeeInterface{
    public double salary;
    @Override
    public void calculateSalary(){
        System.out.println("Salary for PartTime Employee is Rs." + salary);
    }
}