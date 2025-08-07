public abstract class EmployeeAbstract {
    public double salary;

    abstract void calculateSalary();

    public static void main(String[] args) {
        FullTimeEmployee employee1 = new FullTimeEmployee();
        PartTimeEmployee employee2 = new PartTimeEmployee();
        employee1.salary = 10000;
        employee2.salary = 4000;

        employee1.calculateSalary();
        employee2.calculateSalary();
    }
}

class FullTimeEmployee extends EmployeeAbstract{
    
    @Override
    public void calculateSalary(){
        System.out.println("Salary for FullTime Employee is Rs." + this.salary);
    }
}

class PartTimeEmployee extends EmployeeAbstract{

    @Override
    public void calculateSalary(){
        System.out.println("Salary for PartTime Employee is Rs." + this.salary);
    }
}
