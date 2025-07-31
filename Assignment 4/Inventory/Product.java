package Inventory;

public class Product {
    int productId;
    String productName;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity){
        this.productId = id;
        this.productName = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void displayProduct(){
        System.out.println("Product ID : " + this.productId);
        System.out.println("Product name : " + this.productName);
        System.out.println("Product Price : " + this.price);
        System.out.println("Quantity : " + this.quantity);
    }

    
}
