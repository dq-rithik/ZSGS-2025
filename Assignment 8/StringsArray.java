public class StringsArray {

    public static void main(String[] args){
        if(args.length == 0){
            System.out.println("No strings provided.");
            return;
        }

        System.out.println("Strings entered through command-line:");

        for(int i = 0; i < args.length; i++){
            System.out.println("String " + (i + 1) + ": " + args[i]);
        }
    }

    
}
