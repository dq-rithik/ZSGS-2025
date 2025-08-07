public class ExceptionPropagation {
    public static void main(String[] args){
        method1();
    }

    public static void method1(){
        try{
            method2();
        }
        catch(ArithmeticException e){
            System.out.println("Exception caught in method1: " + e);
        }
    }

    public static void method2(){
        method3();
    }

    public static void method3(){
        int result = 10 / 0;
    }
}
