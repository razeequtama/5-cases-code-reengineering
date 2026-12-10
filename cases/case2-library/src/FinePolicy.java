class FinePolicy {
    double calculateFine(String memberType, int daysLate) {
        return daysLate * MemberPolicies.forType(memberType).dailyFineRate();
    }
}
