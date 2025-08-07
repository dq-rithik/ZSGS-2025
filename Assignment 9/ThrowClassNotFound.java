public class ThrowClassNotFound {
    public static void main(String[] args) {
        try {
            Class<?> cls = Class.forName("java.util.ArrayList");
            System.out.println("Class Loaded: " + cls.getName() );
        } catch (ClassNotFoundException e) {
            System.out.println("ClassNotFoundException caught!");
            System.out.println("Message: " + e.getMessage());
        }

        System.out.println("Program continues after handling the exception.");
    }
}
