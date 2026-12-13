import java.util.*;

public class GraderFeatureTest {
    private static void assertEquals(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        testNumericQuestionType();
        System.out.println("GraderFeatureTest: all feature tests passed.");
    }

    private static void testNumericQuestionType() {
        Grader g = new Grader();
        g.add(new NumericQuestion("Value of pi (2 decimals)?", "3.14", 10, 0.02));
        g.add(new Question("numeric", "Square root of 16?", "4", 10));

        Submission exactAndWithinTol = new Submission("Ana", Arrays.asList("3.15", "4.0"));
        assertEquals(20, g.score(exactAndWithinTol), "numeric within tolerance and exact");

        Submission outOfRangeAndInvalid = new Submission("Budi", Arrays.asList("3.20", "abc"));
        assertEquals(0, g.score(outOfRangeAndInvalid), "numeric outside tolerance or non-numeric scores 0");
    }
}
