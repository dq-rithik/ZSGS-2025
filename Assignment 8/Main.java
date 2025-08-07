import java.util.*;

class Student implements Comparable<Student>{
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int compareTo(Student other){
        return this.id - other.id;
    }

    public String toString(){
        return id + " " + name + " " + marks;
    }
}

public class Main{
    public static void main(String[] args){
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student(105, "Karthik", 81));
        list.add(new Student(101, "Bhuvanesh", 90));
        list.add(new Student(108, "Priya", 75));

        Collections.sort(list);

        System.out.println("Sorted by ID:");
        for(Student s : list){
            System.out.println(s);
        }
    }
}
