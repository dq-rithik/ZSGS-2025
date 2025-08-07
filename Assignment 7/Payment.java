interface PaymentMethod{
    public void pay(double amount);
}

class CreditCardPayment implements PaymentMethod{
    @Override
    public void pay(double amount){
        System.out.println("Credit card payment successful. Paid Amount Rs." + amount);
    }
}

class DebitCardPayment implements PaymentMethod{
    @Override
    public void pay(double amount){
        System.out.println("Debit card payment successful. Paid Amount Rs." + amount);
    }
}

class UpiPayment implements PaymentMethod{
    @Override
    public void pay(double amount){
        System.out.println("UPI payment successful. Paid Amount Rs." + amount);
    }
}
public class Payment {
    public static void main(String[] args) {
        CreditCardPayment payment1 = new CreditCardPayment();
        DebitCardPayment payment2 = new DebitCardPayment();
        UpiPayment payment3 = new UpiPayment();

        payment1.pay(12000);
        payment2.pay(2000);
        payment3.pay(6000);
    }
}