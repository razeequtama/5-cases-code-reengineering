class FinePolicy {
    double calculateFine(String memberType, int daysLate) {
        MemberPolicy policy = MemberPolicies.forType(memberType);
        double rawFine = daysLate * policy.dailyFineRate();
        return Math.min(rawFine, policy.maxFine());
    }
}
