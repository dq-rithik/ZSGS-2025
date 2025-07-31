public class PaymentGatewaySystem {
    public static void main(String[] args){
        Payment payment1 = new Payment();
        
        payment1.setTransactionId(101);
        payment1.setPayeeName("Karthik");
        payment1.setPayerName("Bhuvanesh");
        payment1.setAmount(11500);
        payment1.setPaymentMethod("UPI");
        payment1.setTransactionStatus("Success");

        payment1.display();
    }
}

class Payment{
    private int transactionId;
    private String payerName;
    private String payeeName;
    private double amount;
    private String paymentMethod;
    private String transactionStatus;

    //getter
    public int getTransactionId(){
        return this.transactionId;
    }
    
    public String getPayerName(){
        return this.payerName;
    }

    public String getPayeeName(){
        return this.payeeName;
    }

    public double getAmount(){
        return this.amount;
    }

    public String getPaymentMethod(){
        return this.paymentMethod;
    }

    public String getTransactionStatus(){
        return this.transactionStatus;
    }

    // setter
    public void setTransactionId(int id){
        this.transactionId = id;
    }
    
    public void setPayerName(String payerName){
        this.payerName = payerName;
    }

    public void setPayeeName(String payeeName){
        this.payeeName = payeeName;
    }

    public void setAmount(double amount){
        this.amount = amount;
    }

    public void setPaymentMethod(String paymentMethod){
        this.paymentMethod = paymentMethod;
    }

    public void setTransactionStatus(String status){
        this.transactionStatus = status;
    }

    //display
    public void display(){
        System.out.println("Transaction Id : " + this.transactionId);
        System.out.println("Payer Name : " + this.payerName);
        System.out.println("Payee Name : " + this.payeeName);
        System.out.println("Amount : " + this.amount);
        System.out.println("Transaction Method : " + this.paymentMethod);
        System.out.println("Transaction Status : " + this.transactionStatus);
    }
}
