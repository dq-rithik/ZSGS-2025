package Inventory;

public class Main {
    public static void main(String[] args) {
        Store zoho = new Store();

        Store.setStoreDetails("Zoho", "Surandai");

        Product laptops = new Product(0, "ACER", 30000, 10);
        Product mobiles = new Product(1, "Apple", 60000, 15);
        Product tab = new Product(2, "Samsung", 20000, 20);
        Product watch = new Product(3, "Fastrack", 1000, 10);

        zoho.addProduct(laptops);
        zoho.addProduct(mobiles);
        zoho.addProduct(tab);
        zoho.addProduct(watch);

        Store.displayStoreDetails();
        zoho.displayProducts();
    }
}
