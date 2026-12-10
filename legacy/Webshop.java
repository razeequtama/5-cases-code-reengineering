// Webshop - legacy e-commerce backend.  javac Webshop.java && java Webshop
import java.util.*;

class Product {
    String name; String sku; double price; String category; int stock; double weightKg;
    Product(String name, String sku, double price, String category, int stock, double weightKg){
        this.name=name; this.sku=sku; this.price=price; this.category=category; this.stock=stock; this.weightKg=weightKg;
    }
}
class Customer {
    String name; String type; String email; String street; String city; String country;
    Customer(String name, String type, String email, String street, String city, String country){
        this.name=name; this.type=type; this.email=email; this.street=street; this.city=city; this.country=country;
    }
}
class LineItem {
    Product product; int qty;
    LineItem(Product product, int qty){ this.product=product; this.qty=qty; }
}
public class Webshop {
    List<Product> catalog = new ArrayList<>();
    List<Customer> customers = new ArrayList<>();
    List<String> log = new ArrayList<>();
    void addProduct(Product p){ catalog.add(p); }
    void addCustomer(Customer c){ customers.add(c); }
    Product find(String sku){ for (Product p : catalog) if (p.sku.equals(sku)) return p; return null; }

    double checkout(Customer customer, List<LineItem> items) {
        double subtotal = 0;
        for (LineItem li : items) subtotal += li.product.price * li.qty;
        double discount = 0;
        if (customer.type.equals("regular")) discount = 0;
        else if (customer.type.equals("premium")) discount = subtotal * 0.05;
        else if (customer.type.equals("vip")) discount = subtotal >= 1000000 ? subtotal * 0.15 : subtotal * 0.10;
        double afterDiscount = subtotal - discount;
        double weight = 0;
        for (LineItem li : items) weight += li.product.weightKg * li.qty;
        double shipping;
        if (customer.country.equals("ID")) shipping = afterDiscount >= 500000 ? 0 : 20000 + weight * 2000;
        else if (customer.country.equals("SG")) shipping = 35000 + weight * 4000;
        else if (customer.country.equals("US")) shipping = 90000 + weight * 9000;
        else shipping = 50000 + weight * 5000;
        double tax = afterDiscount * 0.11;
        double total = afterDiscount + shipping + tax;
        for (LineItem li : items) {
            if (li.product.stock < li.qty) { System.out.println("Out of stock: " + li.product.name); return -1; }
            li.product.stock -= li.qty;
        }
        log.add("Order " + customer.email + " total " + total);
        System.out.println("Email to " + customer.email + ": order to " + customer.street + ", " + customer.city + " confirmed.");
        System.out.println("Customer : " + customer.name + " (" + customer.type + ")");
        System.out.println("Subtotal : " + subtotal + "  Discount : " + discount);
        System.out.println("Shipping : " + shipping + "  Tax : " + tax);
        System.out.println("Total    : " + total);
        return total;
    }
    double quote(Customer customer, List<LineItem> items) {
        double subtotal = 0;
        for (LineItem li : items) subtotal += li.product.price * li.qty;
        double discount = 0;
        if (customer.type.equals("regular")) discount = 0;
        else if (customer.type.equals("premium")) discount = subtotal * 0.05;
        else if (customer.type.equals("vip")) discount = subtotal >= 1000000 ? subtotal * 0.15 : subtotal * 0.10;
        return (subtotal - discount) * 1.11;
    }
    public static void main(String[] a) {
        Webshop shop = new Webshop();
        Product laptop = new Product("Laptop", "LP1", 800000, "electronics", 5, 2.0);
        Product mouse = new Product("Mouse", "MS1", 50000, "electronics", 50, 0.2);
        shop.addProduct(laptop); shop.addProduct(mouse);
        Customer ana = new Customer("Ana", "vip", "ana@mail.com", "Jl. Merdeka 1", "Bekasi", "ID");
        shop.addCustomer(ana);
        List<LineItem> cart = new ArrayList<>();
        cart.add(new LineItem(laptop, 2)); cart.add(new LineItem(mouse, 3));
        System.out.println("Quote: " + shop.quote(ana, cart));
        shop.checkout(ana, cart);
        System.out.println("Laptop stock now: " + laptop.stock);
    }
}
