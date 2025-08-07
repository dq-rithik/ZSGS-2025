public class Employee {
    private int id;
    private String name;
    private String designation;
    private String department;
    private double monthlySalary;

    //setter
    public void setId(int id){
        this.id = id;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setDesignation(String designation){
        this.designation = designation;
    }

    public void setDepartment(String department){
        this.department = department;
    }

    public void setSalary(double salary){
        this.monthlySalary = salary;
    }

    //getter
    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getDesignation(){
        return this.designation;
    }

    public String getDepartment(){
        return this.department;
    }

    public double getSalary(){
        return this.monthlySalary;
    }
    //method to calculate the annual salary
    public double annualSalary(){
        return this.monthlySalary * 12;
    }

    //main method
    public static void main(String[] args) {
        Employee employee1 = new Employee();

        employee1.setId(111);
        employee1.setName("Karthik");
        employee1.setDesignation("Developer");
        employee1.setDepartment("Full-Stack");
        employee1.setSalary(55000);

        System.out.println(employee1.name + "'s Annual Salary is " + employee1.annualSalary());
    }
}
