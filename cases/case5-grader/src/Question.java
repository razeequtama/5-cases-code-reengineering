import java.util.*;

class Question {
    String type;
    String prompt;
    String answer;
    int points;

    Question(String type, String prompt, String answer, int points) {
        this.type = type;
        this.prompt = prompt;
        this.answer = answer;
        this.points = points;
    }

    int score(String response) {
        return create(type, prompt, answer, points).score(response);
    }

    static Question create(String type, String prompt, String answer, int points) {
        if (type.equals("mc")) return new McQuestion(prompt, answer, points);
        if (type.equals("tf")) return new TfQuestion(prompt, answer, points);
        if (type.equals("short")) return new ShortQuestion(prompt, answer, points);
        if (type.equals("multi")) return new MultiQuestion(prompt, answer, points);
        if (type.equals("numeric")) return new NumericQuestion(prompt, answer, points);
        return new UnknownQuestion(type, prompt, answer, points);
    }
}

abstract class ExactMatchQuestion extends Question {
    ExactMatchQuestion(String type, String prompt, String answer, int points) {
        super(type, prompt, answer, points);
    }

    @Override
    int score(String response) {
        return response.equalsIgnoreCase(answer) ? points : 0;
    }
}

class McQuestion extends ExactMatchQuestion {
    McQuestion(String prompt, String answer, int points) {
        super("mc", prompt, answer, points);
    }
}

class TfQuestion extends ExactMatchQuestion {
    TfQuestion(String prompt, String answer, int points) {
        super("tf", prompt, answer, points);
    }
}

class ShortQuestion extends Question {
    ShortQuestion(String prompt, String answer, int points) {
        super("short", prompt, answer, points);
    }

    @Override
    int score(String response) {
        return response.trim().equalsIgnoreCase(answer.trim()) ? points : 0;
    }
}

class MultiQuestion extends Question {
    MultiQuestion(String prompt, String answer, int points) {
        super("multi", prompt, answer, points);
    }

    @Override
    int score(String response) {
        String[] want = answer.split(",");
        String[] got = response.split(",");
        Arrays.sort(want);
        Arrays.sort(got);
        return Arrays.equals(want, got) ? points : 0;
    }
}

class NumericQuestion extends Question {
    private static final double DEFAULT_TOLERANCE = 0.01;
    private final double tolerance;

    NumericQuestion(String prompt, String answer, int points) {
        this(prompt, answer, points, DEFAULT_TOLERANCE);
    }

    NumericQuestion(String prompt, String answer, int points, double tolerance) {
        super("numeric", prompt, answer, points);
        this.tolerance = tolerance;
    }

    @Override
    int score(String response) {
        try {
            double expected = Double.parseDouble(answer.trim());
            double actual = Double.parseDouble(response.trim());
            return Math.abs(actual - expected) <= tolerance ? points : 0;
        } catch (NumberFormatException ex) {
            return 0;
        }
    }
}

class UnknownQuestion extends Question {
    UnknownQuestion(String type, String prompt, String answer, int points) {
        super(type, prompt, answer, points);
    }

    @Override
    int score(String response) {
        return 0;
    }
}
