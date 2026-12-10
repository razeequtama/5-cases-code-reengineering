class FinePolicy {
    double calculateFine(String memberType, int daysLate) {
        if (memberType.equals("student")) return daysLate * 1000;
        if (memberType.equals("staff")) return daysLate * 500;
        return daysLate * 2000;
    }
}
