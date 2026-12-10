class LoanPolicy {
    int borrowLimit(String memberType) {
        return MemberPolicies.forType(memberType).borrowLimit();
    }

    int loanPeriodDays(String memberType) {
        return MemberPolicies.forType(memberType).loanPeriodDays();
    }
}
