import java.util.*;

public class WebshopTest {
    private static void assertEquals(double expected, double actual, String label) {
        if (Math.abs(expected - actual) > 1e-4) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertEquals(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertTrue(boolean cond, String label) {
        if (!cond) {
            throw new AssertionError(label + ": expected true");
        }
    }

    public static void main(String[] args) {
        testFindProduct();
        testQuoteCustomerTiers();
        testCheckoutShippingCountriesAndFreeThreshold();
        testCheckoutOutOfStock();
        System.out.println("WebshopTest: all characterization tests passed.");
    }

    private static void testFindProduct() {
        Webshop shop = new Webshop();
        Product laptop = new Product("Laptop", "LP1", 800000, "electronics", 5, 2.0);
        shop.addProduct(laptop);
        assertTrue(shop.find("LP1") == laptop, "find existing sku");
        assertTrue(shop.find("MISSING") == null, "find missing sku");
    }

    private static void testQuoteCustomerTiers() {
        Webshop shop = new Webshop();
        Product p = new Product("Item", "I1", 500000, "general", 10, 1.0);
        List<LineItem> smallCart = Collections.singletonList(new LineItem(p, 1));
        List<LineItem> largeCart = Collections.singletonList(new LineItem(p, 2));

        Customer regular = new Customer("R", "regular", "r@mail.com", "St 1", "City", "ID");
        Customer premium = new Customer("P", "premium", "p@mail.com", "St 1", "City", "ID");
        Customer vip = new Customer("V", "vip", "v@mail.com", "St 1", "City", "ID");
        Customer other = new Customer("O", "guest", "o@mail.com", "St 1", "City", "ID");

        assertEquals(555000.0, shop.quote(regular, smallCart), "regular quote");
        assertEquals(527250.0, shop.quote(premium, smallCart), "premium quote (5% off)");
        assertEquals(499500.0, shop.quote(vip, smallCart), "vip quote < 1M (10% off)");
        assertEquals(943500.0, shop.quote(vip, largeCart), "vip quote >= 1M (15% off)");
        assertEquals(555000.0, shop.quote(other, smallCart), "unknown tier quote (0% off)");

        Product laptop = new Product("Laptop", "LP1", 800000, "electronics", 5, 2.0);
        Product mouse = new Product("Mouse", "MS1", 50000, "electronics", 50, 0.2);
        List<LineItem> anaCart = Arrays.asList(new LineItem(laptop, 2), new LineItem(mouse, 3));
        assertEquals(1651125.0, shop.quote(vip, anaCart), "Ana sample quote");
    }

    private static void testCheckoutShippingCountriesAndFreeThreshold() {
        // ID free shipping when afterDiscount >= 500_000
        Webshop shop = new Webshop();
        Product laptop = new Product("Laptop", "LP1", 800000, "electronics", 5, 2.0);
        Product mouse = new Product("Mouse", "MS1", 50000, "electronics", 50, 0.2);
        shop.addProduct(laptop);
        shop.addProduct(mouse);

        Customer anaId = new Customer("Ana", "vip", "ana@mail.com", "Jl. Merdeka 1", "Bekasi", "ID");
        List<LineItem> anaCart = Arrays.asList(new LineItem(laptop, 2), new LineItem(mouse, 3));
        assertEquals(1651125.0, shop.checkout(anaId, anaCart), "ID free shipping checkout");
        assertEquals(3, laptop.stock, "laptop stock reduced");
        assertEquals(47, mouse.stock, "mouse stock reduced");
        assertEquals(1, shop.log.size(), "order logged");

        // ID paid shipping when afterDiscount < 500_000: weight=2*0.2=0.4 -> 20000 + 800 = 20800
        Customer regId = new Customer("Budi", "regular", "b@mail.com", "St 2", "Jakarta", "ID");
        assertEquals(131800.0, shop.checkout(regId, Collections.singletonList(new LineItem(mouse, 2))),
                "ID paid shipping checkout");

        // SG shipping: subtotal=100000, tax=11000, weight=0.4 -> shipping=35000+1600=36600
        Customer sg = new Customer("C", "regular", "c@mail.com", "Orchard", "SG", "SG");
        assertEquals(147600.0, shop.checkout(sg, Collections.singletonList(new LineItem(mouse, 2))),
                "SG shipping checkout");

        // US shipping: shipping=90000+3600=93600
        Customer us = new Customer("D", "regular", "d@mail.com", "5th Ave", "NYC", "US");
        assertEquals(204600.0, shop.checkout(us, Collections.singletonList(new LineItem(mouse, 2))),
                "US shipping checkout");

        // Other country shipping: shipping=50000+2000=52000
        Customer other = new Customer("E", "regular", "e@mail.com", "Main", "KL", "MY");
        assertEquals(163000.0, shop.checkout(other, Collections.singletonList(new LineItem(mouse, 2))),
                "default country shipping checkout");
    }

    private static void testCheckoutOutOfStock() {
        Webshop shop = new Webshop();
        Product limited = new Product("Limited", "L1", 100000, "misc", 1, 1.0);
        shop.addProduct(limited);
        Customer c = new Customer("A", "regular", "a@mail.com", "St", "City", "ID");

        double result = shop.checkout(c, Collections.singletonList(new LineItem(limited, 2)));
        assertEquals(-1.0, result, "out of stock returns -1");
        assertEquals(1, limited.stock, "stock unchanged on failure");
        assertEquals(0, shop.log.size(), "no log entry on failure");
    }
}
