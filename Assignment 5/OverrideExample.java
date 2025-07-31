class Parent{
    private void privateMethod(){
        System.out.println("Parent's privateMethod");
    }

    static void staticMethod(){
        System.out.println("Parent's staticMethod");
    }

    public final void finalMethod(){
        System.out.println("Parent's finalMethod");
    }

    public void instanceMethod(){
        System.out.println("Parent's instanceMethod");
    }

    public Parent(){
        System.out.println("Parent Constructor");
    }
}

class Child extends Parent{
    private void privateMethod(){
        System.out.println("Child's privateMethod");
    }

    static void staticMethod(){
        System.out.println("Child's staticMethod");
    }

    @Override
    public void instanceMethod(){
        System.out.println("Child's instanceMethod");
    }

    public Child(){
        System.out.println("Child Constructor");
    }
}

public class OverrideExample{
    public static void main(String[] args){
        Parent obj1 = new Child();
        obj1.instanceMethod();
        obj1.finalMethod();
        Parent.staticMethod();
        Child.staticMethod();
        new Child();
    }
}
