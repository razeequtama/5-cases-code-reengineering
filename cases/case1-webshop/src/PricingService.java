import java.util.*;

class PricingService {
    private static final double TAX_RATE = 0.11;

    double subtotal(List<LineItem> items) {
        double sum = 0;
        for (LineItem li : items) {
            sum += li.product.price * li.qty;
        }
        return sum;
    }

    double discount(Customer customer, double subtotal) {
        if (customer.type.equals("regular")) return 0;
        if (customer.type.equals("premium")) return subtotal * 0.05;
        if (customer.type.equals("vip")) return subtotal >= 1000000 ? subtotal * 0.15 : subtotal * 0.10;
        return 0;
    }

    double tax(double taxableAmount) {
        return taxableAmount * TAX_RATE;
    }
}
