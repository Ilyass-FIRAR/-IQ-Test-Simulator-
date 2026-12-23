import model.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Question> questions = new ArrayList<>();

        questions.add(new LogicQuestion(
            1,
            "Quel est le prochain nombre : 2, 4, 8, 16, ?",
            new String[]{"18", "24", "32", "64"},
            "C",
            "Facile",
            10
        ));

        questions.add(new MathQuestion(
            2,
            "Combien font 15 x 4 ?",
            new String[]{"45", "50", "60", "75"},
            "C",
            "Facile",
            10
        ));

        questions.add(new VisualQuestion(
            3,
            "O - X - O - X - O - ?",
            new String[]{"O", "X", "Y", "Z"},
            "B",
            "Moyen",
            20
        ));

        for (Question q : questions) {
            q.displayQuestion();
            System.out.println();
        }
    }
}