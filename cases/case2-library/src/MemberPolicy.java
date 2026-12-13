import java.util.*;

interface MemberPolicy {
    int borrowLimit();
    int loanPeriodDays();
    double dailyFineRate();
    double maxFine();
}

class StudentPolicy implements MemberPolicy {
    @Override public int borrowLimit() { return 5; }
    @Override public int loanPeriodDays() { return 14; }
    @Override public double dailyFineRate() { return 1000; }
    @Override public double maxFine() { return 15_000; }
}

class StaffPolicy implements MemberPolicy {
    @Override public int borrowLimit() { return 20; }
    @Override public int loanPeriodDays() { return 30; }
    @Override public double dailyFineRate() { return 500; }
    @Override public double maxFine() { return 10_000; }
}

class GuestPolicy implements MemberPolicy {
    @Override public int borrowLimit() { return 2; }
    @Override public int loanPeriodDays() { return 7; }
    @Override public double dailyFineRate() { return 2000; }
    @Override public double maxFine() { return 30_000; }
}

class MemberPolicies {
    private static final MemberPolicy DEFAULT_POLICY = new GuestPolicy();
    private static final Map<String, MemberPolicy> POLICIES = Map.of(
        "student", new StudentPolicy(),
        "staff", new StaffPolicy()
    );

    static MemberPolicy forType(String memberType) {
        return POLICIES.getOrDefault(memberType, DEFAULT_POLICY);
    }
}
