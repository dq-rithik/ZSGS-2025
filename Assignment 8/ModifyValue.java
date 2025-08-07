public class ModifyValue {
    public static void modifyPrimitive(int number) {
        number = number + 10;
        System.out.println("Inside modifyPrimitive: " + number);
    }

    public static void modifyObjectValue(StringBuilder text) {
        text.append(" World");
        System.out.println("Inside modifyObjectValue: " + text);
    }

    public static void reassignObject(StringBuilder text) {
        text = new StringBuilder("New Text");
        System.out.println("Inside reassignObject: " + text);
    }

    public static void main(String[] args) {
        int num = 5;
        System.out.println("Before modifyPrimitive: " + num);
        modifyPrimitive(num);
        System.out.println("After modifyPrimitive: " + num);

        StringBuilder message = new StringBuilder("Hello");
        System.out.println("\nBefore modifyObjectValue: " + message);
        modifyObjectValue(message);
        System.out.println("After modifyObjectValue: " + message);

        System.out.println("\nBefore reassignObject: " + message);
        reassignObject(message);
        System.out.println("After reassignObject: " + message);
    }
}
