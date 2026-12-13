// Payroll - legacy pay engine.  javac Payroll.java && java Payroll
import java.util.*;

class Employee {
    String name; String type; double rate; int hours; int dependents; String region;
    Employee(String name, String type, double rate, int hours, int dependents, String region){
        this.name=name; this.type=type; this.rate=rate; this.hours=hours; this.dependents=dependents; this.region=region;
    }
}
public class Payroll {
    List<Employee> employees = new ArrayList<>();
    void add(Employee e){ employees.add(e); }
    double pay(Employee e) {
        double gross;
        if (e.type.equals("hourly")) {
            if (e.hours > 160) gross = 160 * e.rate + (e.hours - 160) * e.rate * 1.5;
            else gross = e.hours * e.rate;
        } else if (e.type.equals("salaried")) {
            gross = e.rate;
            if (e.hours > 200) gross = gross + (e.hours - 200) * (e.rate / 200) * 0.5;
        } else {
            gross = e.hours * e.rate;
        }
        double tax;
        if (e.region.equals("west")) {
            if (gross <= 5000000) tax = gross * 0.05;
            else if (gross <= 10000000) tax = gross * 0.15;
            else tax = gross * 0.25;
        } else if (e.region.equals("east")) {
            if (gross <= 6000000) tax = gross * 0.04;
            else tax = gross * 0.20;
        } else {
            tax = gross * 0.10;
        }
        double allowance = e.dependents * 300000;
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
