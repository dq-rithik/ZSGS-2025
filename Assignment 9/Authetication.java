import java.util.Scanner;

class AuthenticationException extends Exception{
    public AuthenticationException(String message){
        super(message);
    }
}

public class Authetication{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        try{
            login(username, password);
            System.out.println("Login successful.");
        }
        catch(AuthenticationException e){
            System.out.println("Login failed: " + e.getMessage());
        }

        scanner.close();
    }

    public static void login(String username, String password) throws AuthenticationException{
        String correctUsername = "karthik";
        String correctPassword = "2001";

        if(!username.equals(correctUsername) || !password.equals(correctPassword)){
            throw new AuthenticationException("Invalid username or password.");
        }
    }
}
