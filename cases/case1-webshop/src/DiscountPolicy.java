interface DiscountPolicy {
    double discount(double subtotal);
}

class RegularDiscount implements DiscountPolicy {
    @Override
    public double discount(double subtotal) {
        return 0;
    }
}

class PremiumDiscount implements DiscountPolicy {
    private static final double RATE = 0.05;

    @Override
    public double discount(double subtotal) {
        return subtotal * RATE;
    }
}

class VipDiscount implements DiscountPolicy {
    private static final double HIGH_TIER_THRESHOLD = 1_000_000;
    private static final double BASE_RATE = 0.10;
    private static final double HIGH_RATE = 0.15;

    @Override
    public double discount(double subtotal) {
        return subtotal >= HIGH_TIER_THRESHOLD ? subtotal * HIGH_RATE : subtotal * BASE_RATE;
    }
}
