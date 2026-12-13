class GradeScale {
    private static final double GRADE_A_MIN = 85.0;
    private static final double GRADE_B_MIN = 70.0;
    private static final double GRADE_C_MIN = 60.0;

    static String letterFor(double percentage) {
        if (percentage >= GRADE_A_MIN) return "A";
        if (percentage >= GRADE_B_MIN) return "B";
        if (percentage >= GRADE_C_MIN) return "C";
        return "F";
    }
}
