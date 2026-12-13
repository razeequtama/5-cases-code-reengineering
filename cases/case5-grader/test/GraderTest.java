import java.util.*;

public class GraderTest {
    private static void assertEquals(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertEquals(String expected, String actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + ": expected '" + expected + "' but got '" + actual + "'");
        }
    }

    public static void main(String[] args) {
        testAllQuestionTypes();
        testMissingAndWrongResponses();
        testGradeBandsAndEmptyQuiz();
        System.out.println("GraderTest: all characterization tests passed.");
    }

    private static void testAllQuestionTypes() {
        Grader g = new Grader();
        g.add(new Question("mc", "2+2?", "4", 10));
        g.add(new Question("tf", "Java is OO?", "true", 5));
        g.add(new Question("short", "Capital of France?", "Paris", 15));
        g.add(new Question("multi", "Even numbers?", "2,4,6", 20));

        assertEquals(50, g.maxScore(), "maxScore");
        Submission ana = new Submission("Ana", Arrays.asList("4", "TRUE", "  paris ", "6,2,4"));
        assertEquals(50, g.score(ana), "Ana full score");
        assertEquals("Ana: 50/50 (100.0%) -> A", g.report(ana), "Ana report");

        Submission budi = new Submission("Budi", Arrays.asList("3", "true", "London", "2,4"));
        assertEquals(5, g.score(budi), "Budi partial matches");
        assertEquals("Budi: 5/50 (10.0%) -> F", g.report(budi), "Budi report");
    }

    private static void testMissingAndWrongResponses() {
        Grader g = new Grader();
        g.add(new Question("mc", "Q1", "a", 10));
        g.add(new Question("short", "Q2", "ok", 10));

        Submission shortSub = new Submission("Short", Collections.singletonList("A"));
        assertEquals(10, g.score(shortSub), "missing trailing responses treated as empty");
    }

    private static void testGradeBandsAndEmptyQuiz() {
        Grader empty = new Grader();
        assertEquals(0, empty.maxScore(), "empty quiz maxScore");
        assertEquals("Zero: 0/0 (0.0%) -> F",
                empty.report(new Submission("Zero", Collections.emptyList())), "empty quiz report");

        Grader g = new Grader();
        g.add(new Question("mc", "Q1", "1", 85));
        g.add(new Question("mc", "Q2", "1", 15));
        assertEquals("A85: 85/100 (85.0%) -> A",
                g.report(new Submission("A85", Arrays.asList("1", "0"))), "grade A boundary (85%)");

        Grader gBands = new Grader();
        gBands.add(new Question("mc", "Q1", "1", 70));
        gBands.add(new Question("mc", "Q2", "1", 30));
        assertEquals("B70: 70/100 (70.0%) -> B",
                gBands.report(new Submission("B70", Arrays.asList("1", "0"))), "grade B boundary (70%)");

        Grader gC = new Grader();
        gC.add(new Question("mc", "Q1", "1", 60));
        gC.add(new Question("mc", "Q2", "1", 40));
        assertEquals("C60: 60/100 (60.0%) -> C",
                gC.report(new Submission("C60", Arrays.asList("1", "0"))), "grade C boundary (60%)");
    }
}
