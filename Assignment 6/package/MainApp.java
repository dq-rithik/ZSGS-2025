import arithmetic.ArithmeticOperations;
import stringutils.StringUtilities;

public class MainApp{
    public static void main(String[] args){
        ArithmeticOperations arith = new ArithmeticOperations();

        System.out.println("Arithmetic Operations:");
        System.out.println("Add: " + arith.add(10, 5));
        System.out.println("Subtract: " + arith.subtract(10, 5));
        System.out.println("Multiply: " + arith.multiply(10, 5));
        System.out.println("Divide: " + arith.divide(10, 5));
        System.out.println("Modulo: " + arith.modulo(10, 5));

        StringUtilities strUtil = new StringUtilities();

        System.out.println("\nString Utilities:");
        System.out.println("Concatenate: " + strUtil.concatenate("karthik", "Rithik"));
        System.out.println("Reverse: " + strUtil.reverse("Karthik"));
        System.out.println("Length: " + strUtil.getLength("Karthik"));
    }
}
