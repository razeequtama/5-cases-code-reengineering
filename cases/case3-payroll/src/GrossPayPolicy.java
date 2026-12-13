import java.util.*;

interface GrossPayPolicy {
    double computeGross(Employee e);
}

class HourlyGrossPayPolicy implements GrossPayPolicy {
    private static final int REGULAR_HOURS_LIMIT = 160;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    @Override
    public double computeGross(Employee e) {
        if (e.hours > REGULAR_HOURS_LIMIT) {
            return REGULAR_HOURS_LIMIT * e.rate + (e.hours - REGULAR_HOURS_LIMIT) * e.rate * OVERTIME_MULTIPLIER;
        }
        return e.hours * e.rate;
    }
}

class SalariedGrossPayPolicy implements GrossPayPolicy {
    private static final int BASE_HOURS = 200;
    private static final double OVERTIME_BONUS_FACTOR = 0.5;

    @Override
    public double computeGross(Employee e) {
        double gross = e.rate;
        if (e.hours > BASE_HOURS) {
            gross += (e.hours - BASE_HOURS) * (e.rate / BASE_HOURS) * OVERTIME_BONUS_FACTOR;
        }
        return gross;
    }
}

class ContractorGrossPayPolicy implements GrossPayPolicy {
    @Override
    public double computeGross(Employee e) {
        return e.hours * e.rate;
    }
}

class GrossPayPolicies {
    private static final GrossPayPolicy DEFAULT_POLICY = new ContractorGrossPayPolicy();
    private static final Map<String, GrossPayPolicy> POLICIES = Map.of(
        "hourly", new HourlyGrossPayPolicy(),
        "salaried", new SalariedGrossPayPolicy()
    );

    static GrossPayPolicy forType(String employeeType) {
        return POLICIES.getOrDefault(employeeType, DEFAULT_POLICY);
    }
}
