// Grader - legacy quiz/exam scoring.  javac Grader.java && java Grader
import java.util.*;

class Submission {
    String student; List<String> responses;
    Submission(String student, List<String> responses){ this.student=student; this.responses=responses; }
}
public class Grader {
    private static final double PERCENT_SCALE = 100.0;
    List<Question> questions = new ArrayList<>();
    void add(Question q){
        questions.add(q.getClass() == Question.class ? Question.create(q.type, q.prompt, q.answer, q.points) : q);
    }
    int score(Submission sub) {
        int total = 0;
        for (int i = 0; i < questions.size(); i++) {
            String resp = i < sub.responses.size() ? sub.responses.get(i) : "";
            total += questions.get(i).score(resp);
        }
        return total;
    }
    int maxScore() {
        int max = 0;
        for (Question q : questions) max += q.points;
        return max;
    }
    String report(Submission sub) {
        int s = score(sub);
        int max = maxScore();
        double pct = max == 0 ? 0 : (s * PERCENT_SCALE / max);
        String grade = GradeScale.letterFor(pct);
        return sub.student + ": " + s + "/" + max + " (" + pct + "%) -> " + grade;
    }
    public static void main(String[] a) {
        Grader g = new Grader();
        g.add(new Question("mc", "2+2?", "4", 10));
        g.add(new Question("tf", "Java is OO?", "true", 5));
        g.add(new Question("short", "Capital of France?", "Paris", 15));
        g.add(new Question("multi", "Even numbers?", "2,4,6", 20));
        System.out.println(g.report(new Submission("Ana", Arrays.asList("4", "true", "paris", "6,2,4"))));
        System.out.println(g.report(new Submission("Budi", Arrays.asList("3", "true", "London", "2,4"))));
    }
}
