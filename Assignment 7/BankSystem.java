class Customer {
    private String name;
    private String customerId;
    private String address;

    public Customer(String name, String customerId, String address) {
        this.name = name;
        this.customerId = customerId;
        this.address = address;
    }

    public void displayCustomerDetails() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}

class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Rs." + amount + " deposited.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount, double withdrawalLimit) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > withdrawalLimit) {
            System.out.println("Withdrawal amount exceeds the bank limit of Rs." + withdrawalLimit);
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Rs." + amount + " withdrawn.");
        }
    }

    public void displayBalance(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: Rs." + balance);
    }
}

abstract class RBI{
    Customer customer;
    Account account;

    public RBI(Customer customer, Account account) {
        this.customer = customer;
        this.account = account;
    }

    public void showCustomerInfo() {
        customer.displayCustomerDetails();
    }

    public void showAccountInfo() {
        account.displayBalance();
    }

    public void depositMoney(double amount) {
        account.deposit(amount);
    }

    public void withdrawMoney(double amount) {
        account.withdraw(amount, getWithdrawalLimit());
    }

    public abstract double getInterestRate();
    public abstract double getWithdrawalLimit();
}

class SBI extends RBI {
    public SBI(Customer c, Account a) {
        super(c, a);
    }

    public double getInterestRate() {
        return 6.5;
    }

    public double getWithdrawalLimit() {
        return 40000;
    }
}

class ICICI extends RBI {
    public ICICI(Customer c, Account a) {
        super(c, a);
    }

    public double getInterestRate() {
        return 7.0;
    }

    public double getWithdrawalLimit() {
        return 50000;
    }
}

class PNB extends RBI {
    public PNB(Customer c, Account a) {
        super(c, a);
    }

    public double getInterestRate() {
        return 6.8;
    }

    public double getWithdrawalLimit() {
        return 45000;
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Customer c1 = new Customer("Rahul Kumar", "C101", "Delhi");
        Account a1 = new Account("A1001", 100000);
        RBI sbi = new SBI(c1, a1);

        System.out.println("---- SBI BANK ----");
        sbi.showCustomerInfo();
        sbi.showAccountInfo();
        System.out.println("Interest Rate: " + sbi.getInterestRate() + "%");
        System.out.println("Withdrawal Limit: ₹" + sbi.getWithdrawalLimit());

        sbi.depositMoney(5000);
        sbi.withdrawMoney(10000);
        sbi.showAccountInfo();

        System.out.println("\n---- ICICI BANK ----");
        Customer c2 = new Customer("Sneha Reddy", "C202", "Hyderabad");
        Account a2 = new Account("A2002", 80000);
        RBI icici = new ICICI(c2, a2);

        icici.showCustomerInfo();
        icici.showAccountInfo();
        System.out.println("Interest Rate: " + icici.getInterestRate() + "%");
        System.out.println("Withdrawal Limit: ₹" + icici.getWithdrawalLimit());

        icici.depositMoney(10000);
        icici.withdrawMoney(60000);
        icici.showAccountInfo();
    }
}
