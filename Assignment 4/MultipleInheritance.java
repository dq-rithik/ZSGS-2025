
class A {
    void show() {
        System.out.println("Class A");
    }
}

class B {
    void show() {
        System.out.println("Class B");
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        System.out.println("Java does NOT support multiple inheritance using classes.");
        System.out.println("A class cannot extend more than one class directly.");
        System.out.println("To achieve multiple inheritance, use interfaces instead.");
    }
}


