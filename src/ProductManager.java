import java.util.*;

class Product {
    private String name;
    private double price;

  
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product Name: " + name + ", Price: " + price;
    }
}

public class ProductManager {
    private List<Product> productList;

    public ProductManager() {
        this.productList = new ArrayList<>();
    }

    public void addProduct(String name, double price) {
        productList.add(new Product(name, price));
        System.out.println("Product added successfully.");
    }

    public void deleteProduct(String name) {
        boolean removed = false;
        for (Iterator<Product> iterator = productList.iterator(); iterator.hasNext(); ) {
            Product product = iterator.next();
            if (product.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                removed = true;
                System.out.println("Product " + name + " removed successfully.");
                break;
            }
        }
        if (!removed) {
            System.out.println("Product with name " + name + " not found.");
        }
    }

    public void updateProduct(String oldName, String newName, double newPrice) {
        for (Product product : productList) {
            if (product.getName().equalsIgnoreCase(oldName)) {
                product.setName(newName);
                product.setPrice(newPrice);
                System.out.println("Product updated successfully.");
                return;
            }
        }
        System.out.println("Product with name " + oldName + " not found.");
    }

    public void listProducts() {
        if (productList.isEmpty()) {
            System.out.println("No products available.");
        } else {
            System.out.println("Product List:");
            for (Product product : productList) {
                System.out.println(product);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductManager manager = new ProductManager();

        while (true) {
            System.out.println("\n--- Product Manager ---");
            System.out.println("1. Add Product");
            System.out.println("2. Delete Product");
            System.out.println("3. Update Product");
            System.out.println("4. List Products");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter product name: ");
                    String addName = scanner.nextLine();
                    System.out.print("Enter product price: ");
                    double addPrice = scanner.nextDouble();
                    manager.addProduct(addName, addPrice);
                    break;

                case 2:
                    System.out.print("Enter product name to delete: ");
                    String deleteName = scanner.nextLine();
                    manager.deleteProduct(deleteName);
                    break;

                case 3:
                    System.out.print("Enter the product name to update: ");
                    String oldName = scanner.nextLine();
                    System.out.print("Enter the new product name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter the new product price: ");
                    double newPrice = scanner.nextDouble();
                    manager.updateProduct(oldName, newName, newPrice);
                    break;

                case 4:
                    manager.listProducts();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
