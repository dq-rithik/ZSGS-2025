public class BankAccount {
    private String name;
    private int accountNumber;
    private double balance;

    public static void main(String[] args) {
        BankAccount user1 = new BankAccount();
        user1.setName("karthik");
        user1.setAccountNumber(11301010);
        user1.setBalance(-1);

        user1.displayInfo();
        System.out.println(user1.deposit(2999.55));
        System.out.println();
        user1.withdraw(2000);

    }

    //setter
    public void setName(String name){
        this.name = name;
    }

    public void setAccountNumber(int number){
        this.accountNumber = number;
    }

    public void setBalance(double balance){
        if(balance < 0){
            this.balance = 0;
        }
        else
            this.balance = balance;
    }

    //getter
    public String getName(){
        return this.name;
    }

    public int getAccountNumber(){
        return this.accountNumber;
    }

    public double getBalance(){
        return this.balance;
    }

    //methods
    public double deposit(double amount){
        this.balance += amount;
        return balance;
    }

    public void withdraw(double amount){
        if(this.balance >= amount){
            this.balance = this.balance - amount;
            System.out.println("Current Balance : " + this.balance);
        }
        else{
            System.out.println("Insufficient Fund");
        }
    }

    public void displayInfo(){
        System.out.println("--------Account Details--------");
        System.out.println("Account Holder Name : " + this.name);
        System.out.println("Account Number : " + this.accountNumber);
        System.out.println("Account Balance : " + this.balance);
        System.out.println();
    }
}
