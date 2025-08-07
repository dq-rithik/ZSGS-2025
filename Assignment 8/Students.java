import java.util.*;

class Student{
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString(){
        return id + " " + name + " " + marks;
    }
}

class SortByName implements Comparator<Student>{
    public int compare(Student a, Student b){
        return a.name.compareTo(b.name);
    }
}

class SortByMarks implements Comparator<Student>{
    public int compare(Student a, Student b){
        return b.marks - a.marks;
    }
}

public class Students{
    public static void main(String[] args){
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student(101, "Ravi", 85));
        list.add(new Student(102, "Anita", 92));
        list.add(new Student(103, "Karan", 78));

        System.out.println("Sorted by Name:");
        Collections.sort(list, new SortByName());
        for(Student s : list){
            System.out.println(s);
        }

        System.out.println("\nSorted by Marks:");
        Collections.sort(list, new SortByMarks());
        for(Student s : list){
            System.out.println(s);
        }
    }
}
