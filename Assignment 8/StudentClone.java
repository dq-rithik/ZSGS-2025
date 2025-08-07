public class StudentClone implements Cloneable{
    String name;
    int rollNo;
    String department;

    StudentClone(String name, int rollNo, String department){
        this.name = name;
        this.rollNo = rollNo;
        this.department = department;
    }

    @Override
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }

    public void display(){
        System.out.println("Name: " + this.name + ", Roll No: " + this.rollNo + ", Department: " + this.department);
    }

    public static void main(String[] args){
        StudentClone s1 = new StudentClone("Karthik", 101, "Information Technology");

        try{
            StudentClone s2 = (StudentClone) s1.clone();

            System.out.println("Original Object:");
            s1.display();

            System.out.println();

            System.out.println("Cloned Object:");
            s2.display();
        }
        catch(CloneNotSupportedException e){
            System.out.println("Cloning failed: " + e.getMessage());
        }
    }
}
