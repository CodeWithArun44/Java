abstract class Question {
    String questionText;
    final int maximumMarks;

    Question(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }

    abstract int evaluateAnswer(String answer);

    void display() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }
}

class MCQQuestion extends Question {
    String correctAnswer;

    MCQQuestion(String text, int marks, String correctAnswer) {
        super(text, marks);
        this.correctAnswer = correctAnswer;
    }

    int evaluateAnswer(String answer) {
        return answer.equalsIgnoreCase(correctAnswer) ? maximumMarks : 0;
    }
}

class DescriptiveQuestion extends Question {
    String expectedKeyword;

    DescriptiveQuestion(String text, int marks, String keyword) {
        super(text, marks);
        this.expectedKeyword = keyword;
    }

    int evaluateAnswer(String answer) {
        return answer.toLowerCase().contains(expectedKeyword.toLowerCase())
                ? maximumMarks : 0;
    }
}

public class OnlineExaminationPlatform {
    public static void main(String[] args) {
        Question q1 = new MCQQuestion("Which is a programming language?", 2, "Java");
        Question q2 = new DescriptiveQuestion("Explain OOP.", 5, "object");

        q1.display();
        System.out.println("Marks: " + q1.evaluateAnswer("Java"));

        System.out.println();
        q2.display();
        System.out.println("Marks: " + q2.evaluateAnswer("OOP uses objects and classes."));
    }
}
