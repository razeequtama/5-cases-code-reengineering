import java.util.*;

class ShippingCalculator implements ShippingProvider {
    static double totalWeight(List<LineItem> items) {
        double weight = 0;
        for (LineItem li : items) {
            weight += li.product.weightKg * li.qty;
        }
        return weight;
    }

    double calculate(String country, double afterDiscount, List<LineItem> items) {
        return calculate(country, afterDiscount, totalWeight(items));
    }

    @Override
    public double calculate(String country, double afterDiscount, double weightKg) {
        if (country.equals("ID")) {
            return afterDiscount >= 500000 ? 0 : 20000 + weightKg * 2000;
        }
        if (country.equals("SG")) return 35000 + weightKg * 4000;
        if (country.equals("US")) return 90000 + weightKg * 9000;
        return 50000 + weightKg * 5000;
    }
}
