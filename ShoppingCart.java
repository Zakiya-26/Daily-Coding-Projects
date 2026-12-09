import java.util.ArrayList;
import java.util.Scanner;

class Product {
    String productName;
    double price;
    int quantity;

    Product(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

}

public class ShoppingCart {
    static void addProduct(ArrayList<Product> a, Scanner sc) {
        System.out.println(" Product name:");
        String productName = sc.nextLine();
        System.out.println("price of Product");
        double price = sc.nextDouble();
        System.out.println("Quantity of product");
        int quantity = sc.nextInt();
        Product p = new Product(productName, price, quantity);
        a.add(p);
        System.out.println("Product added successfully!");
    }

    static void displayCart(ArrayList<Product> a) {
        if (a.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }
        for (int i = 0; i < a.size(); i++) {
            System.out.println("productname:" + a.get(i).productName);
            System.out.println("productprice:" + a.get(i).price);
            System.out.println("productquantity:" + a.get(i).quantity);
        }

    }

    static void removeProduct(ArrayList<Product> a, Scanner sc) {
        System.out.println("  Enter Product name:");
        String productName = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < a.size(); i++) {
            if (a.get(i).productName.equals(productName)) {
                found = true;
                a.remove(i);
                break;
            }
        }
        if (!found) {
            System.out.println("Product not found");
        }

    }

    static void updateProduct(ArrayList<Product> a, Scanner sc) {
        System.out.println("  Enter Product name:");
        String productName = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < a.size(); i++) {
            if (a.get(i).productName.equals(productName)) {
                found = true;
                System.out.println("new quantity");
                int q = sc.nextInt();
                if (q > 0) {
                    a.get(i).quantity = q;
                    break;
                }
            }
        }
        if (!found) {
            System.out.println("Product not found");
        }

    }

    static void calculateTotal(ArrayList<Product> a) {
        double total = 0;
        for (int i = 0; i < a.size(); i++) {
            total += a.get(i).price * a.get(i).quantity;
        }
        System.out.println("Total:" + total);
    }

    public static void main(String[] args) {
        ArrayList<Product> a = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("1. AddProduct");
            System.out.println("2. DisplayCart");
            System.out.println("3. Removeproduct");
            System.out.println("4. updateproduct");
            System.out.println("5. calculateTotal");
            System.out.println("6. Exit");
            choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
            case 1:{
                    addProduct(a,sc);
            }
            break;
            case 2:{
                displayCart(a);
            }
            break;
            case 3:{
                removeProduct(a,sc);
            }
            break;
            case 4:{
                updateProduct(a,sc);
            }
            break;
            case 5:{
                calculateTotal(a);
            }
            break;
            case 6:{
                System.out.println("Thank you for shopping");
            }
            break;
            default:{
                System.out.println("Invalid choice");
            }
        }
        }while(choice!=6);

    }
}