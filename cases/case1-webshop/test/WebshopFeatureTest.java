import java.util.*;

public class WebshopFeatureTest {
    private static void assertEquals(double expected, double actual, String label) {
        if (Math.abs(expected - actual) > 1e-4) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        testPrimaryShippingProviderUsedWhenAvailable();
        testFallbackShippingProviderUsedWhenPrimaryFails();
        System.out.println("WebshopFeatureTest: all feature tests passed.");
    }

    private static void testPrimaryShippingProviderUsedWhenAvailable() {
        ShippingProvider express = (country, afterDiscount, weightKg) -> 15_000 + weightKg * 1_000;
        ShippingProvider fallback = new ShippingCalculator();
        Webshop shop = new Webshop(new FallbackShippingProvider(express, fallback));

        Product mouse = new Product("Mouse", "MS1", 50_000, "electronics", 10, 0.5);
        shop.addProduct(mouse);
        Customer customer = new Customer("Budi", "regular", "b@mail.com", "St 1", "Jakarta", "ID");

        // subtotal=100_000, tax=11_000, weight=1.0 -> express shipping = 15_000 + 1_000 = 16_000 -> total=127_000
        double total = shop.checkout(customer, Collections.singletonList(new LineItem(mouse, 2)));
        assertEquals(127_000.0, total, "checkout uses primary express shipping provider");
    }

    private static void testFallbackShippingProviderUsedWhenPrimaryFails() {
        ShippingProvider failingExpress = (country, afterDiscount, weightKg) -> {
            throw new IllegalStateException("Express API timeout");
        };
        ShippingProvider fallback = new ShippingCalculator();
        Webshop shop = new Webshop(new FallbackShippingProvider(failingExpress, fallback));

        Product mouse = new Product("Mouse", "MS1", 50_000, "electronics", 10, 0.2);
        shop.addProduct(mouse);
        Customer customer = new Customer("Budi", "regular", "b@mail.com", "St 2", "Jakarta", "ID");

        // Falls back to ShippingCalculator: ID shipping = 20_000 + 0.4*2_000 = 20_800 -> total=131_800
        double total = shop.checkout(customer, Collections.singletonList(new LineItem(mouse, 2)));
        assertEquals(131_800.0, total, "checkout falls back to standard shipping when primary fails");
    }
}
