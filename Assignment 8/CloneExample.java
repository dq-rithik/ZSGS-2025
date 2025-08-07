class Address implements Cloneable{
    String city;

    Address(String city){
        this.city = city;
    }

    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}

class Person implements Cloneable{
    String name;
    Address address;

    Person(String name, Address address){
        this.name = name;
        this.address = address;
    }

    public Object clone() throws CloneNotSupportedException{
        return super.clone(); // Shallow copy
    }

    public void display(){
        System.out.println("Name: " + name);
        System.out.println("City: " + address.city);
    }
}

public class CloneExample{
    public static void main(String[] args) throws CloneNotSupportedException{
        Address addr = new Address("Chennai");
        Person original = new Person("Arun", addr);
        Person copy = (Person) original.clone();

        System.out.println("Original object:");
        original.display();

        System.out.println("\nCloned object:");
        copy.display();

        System.out.println("\n--- Modifying cloned object's address ---");
        copy.address.city = "Mumbai";

        System.out.println("\nAfter modification:");
        System.out.println("Original object:");
        original.display();

        System.out.println("\nCloned object:");
        copy.display();
    }
}
