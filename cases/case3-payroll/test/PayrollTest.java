public class PayrollTest {
    private static void assertEquals(double expected, double actual, String label) {
        if (Math.abs(expected - actual) > 1e-4) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        testHourlyBranches();
        testSalariedBranches();
        testContractorAndRegions();
        testPayAllSample();
        System.out.println("PayrollTest: all characterization tests passed.");
    }

    private static void testHourlyBranches() {
        Payroll p = new Payroll();
        // <= 160 hours, west <= 5M (5% tax)
        Employee regularHourly = new Employee("H1", "hourly", 20000, 100, 1, "west");
        // gross = 2,000,000; tax = 100,000; allow = 300,000; net = 2,200,000
        assertEquals(2200000.0, p.pay(regularHourly), "hourly <= 160h, west <= 5M");

        // > 160 hours, west > 10M (25% tax)
        Employee highHourly = new Employee("H2", "hourly", 80000, 170, 0, "west");
        // gross = 160*80000 + 10*80000*1.5 = 12,800,000 + 1,200,000 = 14,000,000; tax = 3,500,000; net = 10,500,000
        assertEquals(10500000.0, p.pay(highHourly), "hourly > 160h, west > 10M");
    }

    private static void testSalariedBranches() {
        Payroll p = new Payroll();
        // <= 200 hours, east <= 6M (4% tax)
        Employee s1 = new Employee("S1", "salaried", 5000000, 180, 2, "east");
        // gross = 5,000,000; tax = 200,000; allow = 600,000; net = 5,400,000
        assertEquals(5400000.0, p.pay(s1), "salaried <= 200h, east <= 6M");

        // > 200 hours, east > 6M (20% tax)
        Employee s2 = new Employee("Budi", "salaried", 8000000, 210, 1, "east");
        // gross = 8,000,000 + 10 * 40,000 * 0.5 = 8,200,000; tax = 1,640,000; allow = 300,000; net = 6,860,000
        assertEquals(6860000.0, p.pay(s2), "salaried > 200h, east > 6M");
    }

    private static void testContractorAndRegions() {
        Payroll p = new Payroll();
        Employee c = new Employee("Citra", "contractor", 600000, 12, 0, "south");
        // gross = 7,200,000; tax = 720,000; allow = 0; net = 6,480,000
        assertEquals(6480000.0, p.pay(c), "contractor other region 10% tax");
    }

    private static void testPayAllSample() {
        Payroll p = new Payroll();
        p.add(new Employee("Ana", "hourly", 50000, 170, 2, "west"));
        p.add(new Employee("Budi", "salaried", 8000000, 210, 1, "east"));
        p.add(new Employee("Citra", "contractor", 600000, 12, 0, "south"));
        // 8,037,500 + 6,860,000 + 6,480,000 = 21,377,500
        assertEquals(21377500.0, p.payAll(), "sample total payroll");
    }
}
