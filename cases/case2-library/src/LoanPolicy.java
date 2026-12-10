class LoanPolicy {
    int borrowLimit(String memberType) {
        if (memberType.equals("student")) return 5;
        if (memberType.equals("staff")) return 20;
        return 2;
    }

    int loanPeriodDays(String memberType) {
        if (memberType.equals("student")) return 14;
        if (memberType.equals("staff")) return 30;
        return 7;
    }
}
