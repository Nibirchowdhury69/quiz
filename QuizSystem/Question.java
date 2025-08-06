// Question.java
import java.io.Serializable;

public class Question implements Serializable {
    String question;
    String optionA, optionB, optionC, optionD;
    String correctAnswer;

    public Question(String q, String a, String b, String c, String d, String correct) {
        this.question = q;
        this.optionA = a;
        this.optionB = b;
        this.optionC = c;
        this.optionD = d;
        this.correctAnswer = correct;
    }
}
