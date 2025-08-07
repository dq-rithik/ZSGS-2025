public class ExceptionHandling {
    public static void main(String[] args) {
        int[] arr = {2, 5, 1, 4, 0, 7};

        try {
            int quotient = arr[0] / arr[2];
            System.out.println("Quotient: " + quotient);
        }
        catch(ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        catch(ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        catch(Exception e) {
            System.out.println("General Error: " + e.getMessage());
        }
    }
}
