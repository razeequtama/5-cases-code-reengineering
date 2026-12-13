import java.util.*;

interface TaxStrategy {
    double computeTax(double gross);
}

class WestTaxStrategy implements TaxStrategy {
    private static final double LOW_BRACKET = 5_000_000;
    private static final double MID_BRACKET = 10_000_000;
    private static final double LOW_RATE = 0.05;
    private static final double MID_RATE = 0.15;
    private static final double HIGH_RATE = 0.25;

    @Override
    public double computeTax(double gross) {
        if (gross <= LOW_BRACKET) return gross * LOW_RATE;
        if (gross <= MID_BRACKET) return gross * MID_RATE;
        return gross * HIGH_RATE;
    }
}

class EastTaxStrategy implements TaxStrategy {
    private static final double THRESHOLD = 6_000_000;
    private static final double LOW_RATE = 0.04;
    private static final double HIGH_RATE = 0.20;

    @Override
    public double computeTax(double gross) {
        return gross <= THRESHOLD ? gross * LOW_RATE : gross * HIGH_RATE;
    }
}

class FlatTaxStrategy implements TaxStrategy {
    private static final double DEFAULT_RATE = 0.10;

    @Override
    public double computeTax(double gross) {
        return gross * DEFAULT_RATE;
    }
}

class NorthTaxStrategy implements TaxStrategy {
    private static final double LOW_BRACKET = 4_000_000;
    private static final double MID_BRACKET = 8_000_000;
    private static final double LOW_RATE = 0.03;
    private static final double MID_RATE = 0.12;
    private static final double HIGH_RATE = 0.22;

    @Override
    public double computeTax(double gross) {
        if (gross <= LOW_BRACKET) return gross * LOW_RATE;
        if (gross <= MID_BRACKET) return gross * MID_RATE;
        return gross * HIGH_RATE;
    }
}

class TaxStrategies {
    private static final TaxStrategy DEFAULT_STRATEGY = new FlatTaxStrategy();
    private static final Map<String, TaxStrategy> STRATEGIES = Map.of(
        "west", new WestTaxStrategy(),
        "east", new EastTaxStrategy(),
        "north", new NorthTaxStrategy()
    );

    static TaxStrategy forRegion(String region) {
        return STRATEGIES.getOrDefault(region, DEFAULT_STRATEGY);
    }
}
