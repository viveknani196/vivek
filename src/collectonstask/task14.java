package collectonstask;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Product {
    String name;
    double price;
    
    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public String toString() {
        return name + " - ₹" + price;   
    }
}
public class task14 {
	public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 75000));
        products.add(new Product("Headphones", 1200));
        products.add(new Product("Mouse", 450));
        products.add(new Product("Keyboard", 1500));
        products.add(new Product("Pen Drive", 300));
        System.out.println(products);
        // Filter products with price > 500
        ArrayList<Product> filtered = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).price > 500) {
                filtered.add(products.get(i));
            }
        }
        System.out.println("Products with price > ₹500:");
        for (int i = 0; i < filtered.size(); i++) {
            System.out.println(filtered.get(i));
        }
        
        Collections.sort(filtered, new Comparator<Product>() {
            public int compare(Product p1, Product p2) {
                return Double.compare(p2.price, p1.price); // descending order
            }
        });
        
        System.out.println("Filtered products sorted by price (high to low):");
        for (int i = 0; i < filtered.size(); i++) {
            System.out.println(filtered.get(i));
        }
    }
}


