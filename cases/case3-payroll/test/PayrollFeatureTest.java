public class PayrollFeatureTest {
    private static void assertEquals(double expected, double actual, String label) {
        if (Math.abs(expected - actual) > 1e-4) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        testNorthRegionTaxBrackets();
        System.out.println("PayrollFeatureTest: all feature tests passed.");
    }

    private static void testNorthRegionTaxBrackets() {
        Payroll p = new Payroll();

        // <= 4,000,000 -> 3% tax
        Employee low = new Employee("N1", "contractor", 300_000, 10, 0, "north");
        // gross = 3,000,000; tax = 90,000; net = 2,910,000
        assertEquals(2_910_000.0, p.pay(low), "north low bracket (3%)");

        // <= 8,000,000 -> 12% tax
        Employee mid = new Employee("N2", "salaried", 6_000_000, 200, 1, "north");
        // gross = 6,000,000; tax = 720,000; allow = 300,000; net = 5,580,000
        assertEquals(5_580_000.0, p.pay(mid), "north mid bracket (12%)");

        // > 8,000,000 -> 22% tax
        Employee high = new Employee("N3", "contractor", 1_000_000, 10, 0, "north");
        // gross = 10,000,000; tax = 2,200,000; net = 7,800,000
        assertEquals(7_800_000.0, p.pay(high), "north high bracket (22%)");
    }
}
