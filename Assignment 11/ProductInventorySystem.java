import java.io.*;
import java.util.*;

class Product implements Serializable {
    int productId;
    String name;
    double price;
    int quantity;

    public Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return "ID: " + productId + ", Name: " + name + ", Price: " + price + ", Quantity: " + quantity;
    }
}

public class ProductInventorySystem {
    static final String FILE_NAME = "products.dat";

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Product Inventory Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1: addProduct(); break;
                case 2: viewAllProducts(); break;
                case 3: searchProductById(); break;
                case 4: updateProduct(); break;
                case 5: deleteProduct(); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice");
            }
        } while (choice != 0);

        scanner.close();
    }

    static void addProduct() {
        try (Scanner sc = new Scanner(System.in);
             FileOutputStream fos = new FileOutputStream(FILE_NAME, true);
             ObjectOutputStream oos = (new File(FILE_NAME).length() == 0) ?
                     new ObjectOutputStream(fos) : new AppendableObjectOutputStream(fos)) {

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Product Price: ");
            double price = sc.nextDouble();
            System.out.print("Enter Product Quantity: ");
            int qty = sc.nextInt();

            Product product = new Product(id, name, price, qty);
            oos.writeObject(product);
            System.out.println("Product added.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void viewAllProducts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            System.out.println("\n--- All Products ---");
            while (true) {
                Product p = (Product) ois.readObject();
                System.out.println(p);
            }
        } catch (EOFException e) {
            
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void searchProductById() {
        try (Scanner sc = new Scanner(System.in);
             ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            System.out.print("Enter Product ID to search: ");
            int searchId = sc.nextInt();
            boolean found = false;

            while (true) {
                Product p = (Product) ois.readObject();
                if (p.productId == searchId) {
                    System.out.println("Found: " + p);
                    found = true;
                    break;
                }
            }
        }
        catch(EOFException e) {
            System.out.println("Product not found.");
        }
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void updateProduct() {
        List<Product> productList = new ArrayList<>();
        boolean updated = false;

        try (Scanner sc = new Scanner(System.in);
             ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            while (true) {
                productList.add((Product) ois.readObject());
            }
        } catch (EOFException e) {
        
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading products: " + e.getMessage());
        }

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Product ID to update: ");
            int id = sc.nextInt();

            for (Product p : productList) {
                if (p.productId == id) {
                    System.out.print("Enter new price: ");
                    p.price = sc.nextDouble();
                    System.out.print("Enter new quantity: ");
                    p.quantity = sc.nextInt();
                    updated = true;
                    break;
                }
            }

            if (updated) {
                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                    for (Product p : productList) {
                        oos.writeObject(p);
                    }
                    System.out.println("Product updated.");
                }
            } else {
                System.out.println("Product not found.");
            }

        }
        catch(IOException e) {
            System.out.println("Error writing products: " + e.getMessage());
        }
    }

    static void deleteProduct() {
        List<Product> productList = new ArrayList<>();
        boolean deleted = false;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            while (true) {
                productList.add((Product) ois.readObject());
            }
        }
        catch (EOFException e) {
            
        }
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading products: " + e.getMessage());
        }

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Product ID to delete: ");
            int id = sc.nextInt();

            Iterator<Product> iterator = productList.iterator();
            while (iterator.hasNext()) {
                if (iterator.next().productId == id) {
                    iterator.remove();
                    deleted = true;
                    break;
                }
            }

            if (deleted) {
                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                    for (Product p : productList) {
                        oos.writeObject(p);
                    }
                    System.out.println("Product deleted.");
                }
            } else {
                System.out.println("Product not found.");
            }
        } catch (IOException e) {
            System.out.println("Error writing products: " + e.getMessage());
        }
    }

    static class AppendableObjectOutputStream extends ObjectOutputStream {
        public AppendableObjectOutputStream(OutputStream out) throws IOException {
            super(out);
        }
        protected void writeStreamHeader() throws IOException {
        
        }
    }
}
