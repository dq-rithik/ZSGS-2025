package Inventory;

import java.util.ArrayList;

public class Store {
    static String storeName;
    static String storeLocation;

    public static void setStoreDetails(String name, String location){
        Store.storeName = name;
        Store.storeLocation = location;
    }

    public static void displayStoreDetails(){
        System.out.println("Store Name : " + Store.storeName);
        System.out.println("Store Location : " + Store.storeLocation);
    }

    ArrayList<Product> list = new ArrayList<>();

    public void addProduct(Product product){
        list.add(product);
    }

    public void displayProducts(){
        System.out.println("Product List");

        for(Product product : list){
            System.out.println(product.productName + " - " +"id:" + product.productId + " - " +"Rs." + product.price + " - " + "Nos." + product.quantity);
        }
    }
}
