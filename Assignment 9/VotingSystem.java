import java.util.Scanner;

class IneligibleToVoteException extends Exception {
    public IneligibleToVoteException(String message) {
        super(message);
    }
}

public class VotingSystem {
    
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        try {
            registerVoter(name, age);
        }
        catch(IneligibleToVoteException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }

        scanner.close();
    }

    public static void registerVoter(String name, int age) throws IneligibleToVoteException {
        if(age < 18) {
            throw new IneligibleToVoteException(name + ", you must be at least 18 years old to vote.");
        } else {
            System.out.println(name + " You are eligible");
        }
    }
}
