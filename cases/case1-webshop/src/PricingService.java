import java.util.*;

class PricingService {
    private static final double TAX_RATE = 0.11;
    private static final DiscountPolicy DEFAULT_DISCOUNT = new RegularDiscount();
    private static final Map<String, DiscountPolicy> DISCOUNT_POLICIES = Map.of(
        "regular", DEFAULT_DISCOUNT,
        "premium", new PremiumDiscount(),
        "vip", new VipDiscount()
    );

    double subtotal(List<LineItem> items) {
        double sum = 0;
        for (LineItem li : items) {
            sum += li.product.price * li.qty;
        }
        return sum;
    }

    double discount(Customer customer, double subtotal) {
        return DISCOUNT_POLICIES.getOrDefault(customer.type, DEFAULT_DISCOUNT).discount(subtotal);
    }

    double tax(double taxableAmount) {
        return taxableAmount * TAX_RATE;
    }
}
