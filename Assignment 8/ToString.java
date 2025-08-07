class Student{
    int rollNo;
    String name;
    double cgpa;

    Student(int rollNo, String name, double cgpa){
        this.rollNo = rollNo;
        this.name = name;
        this.cgpa = cgpa;
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + "[Roll No: " + rollNo + ", Name: " + name + ", CGPA: " + cgpa + "]";
    }
}

public class ToString{
    public static void main(String[] args){
        Student s1 = new Student(101, "Karthik", 97.5);
        Student s2 = new Student(102, "Bhuvanesh", 92.0);

        System.out.println(s1);
        System.out.println(s2.toString());
    }
}
