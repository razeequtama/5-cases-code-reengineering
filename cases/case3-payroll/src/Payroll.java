// Payroll - legacy pay engine.  javac Payroll.java && java Payroll
import java.util.*;

class Employee {
    String name; String type; double rate; int hours; int dependents; String region;
    Employee(String name, String type, double rate, int hours, int dependents, String region){
        this.name=name; this.type=type; this.rate=rate; this.hours=hours; this.dependents=dependents; this.region=region;
    }
}
public class Payroll {
    private static final double DEPENDENT_ALLOWANCE = 300_000;
    List<Employee> employees = new ArrayList<>();
    void add(Employee e){ employees.add(e); }
    double pay(Employee e) {
        double gross = GrossPayPolicies.forType(e.type).computeGross(e);
        double tax = TaxStrategies.forRegion(e.region).computeTax(gross);
        double allowance = e.dependents * DEPENDENT_ALLOWANCE;
        double net = gross - tax + allowance;
        System.out.println(e.name + " [" + e.type + "/" + e.region + "] gross=" + gross + " tax=" + tax + " allow=" + allowance + " net=" + net);
        return net;
    }
    double payAll() {
        double sum = 0;
        for (Employee e : employees) sum += pay(e);
        System.out.println("Total payroll: " + sum);
        return sum;
    }
    public static void main(String[] a) {
        Payroll p = new Payroll();
        p.add(new Employee("Ana", "hourly", 50000, 170, 2, "west"));
        p.add(new Employee("Budi", "salaried", 8000000, 210, 1, "east"));
        p.add(new Employee("Citra", "contractor", 600000, 12, 0, "south"));
        p.payAll();
    }
}
