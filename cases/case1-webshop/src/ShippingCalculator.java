import java.util.*;

class ShippingCalculator {
    double totalWeight(List<LineItem> items) {
        double weight = 0;
        for (LineItem li : items) {
            weight += li.product.weightKg * li.qty;
        }
        return weight;
    }

    double calculate(String country, double afterDiscount, List<LineItem> items) {
        double weight = totalWeight(items);
        if (country.equals("ID")) {
            return afterDiscount >= 500000 ? 0 : 20000 + weight * 2000;
        }
        if (country.equals("SG")) return 35000 + weight * 4000;
        if (country.equals("US")) return 90000 + weight * 9000;
        return 50000 + weight * 5000;
    }
}
