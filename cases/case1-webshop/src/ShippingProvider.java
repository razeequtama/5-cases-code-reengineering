interface ShippingProvider {
    double calculate(String country, double afterDiscount, double weightKg);
}

class ExpressShippingProvider implements ShippingProvider {
    private static final double BASE_FEE = 15_000;
    private static final double PER_KG_FEE = 1_000;

    @Override
    public double calculate(String country, double afterDiscount, double weightKg) {
        if ("ID".equals(country) || "SG".equals(country)) {
            return BASE_FEE + weightKg * PER_KG_FEE;
        }
        throw new IllegalStateException("Express shipping unavailable for country: " + country);
    }
}

class FallbackShippingProvider implements ShippingProvider {
    private final ShippingProvider primary;
    private final ShippingProvider fallback;

    FallbackShippingProvider(ShippingProvider primary, ShippingProvider fallback) {
        this.primary = primary;
        this.fallback = fallback;
    }

    @Override
    public double calculate(String country, double afterDiscount, double weightKg) {
        try {
            return primary.calculate(country, afterDiscount, weightKg);
        } catch (RuntimeException ex) {
            return fallback.calculate(country, afterDiscount, weightKg);
        }
    }
}
