import model.*;
import service.QuizService;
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

        QuizService quiz = new QuizService();

        System.out.println("Nombre de questions : "
                + questions.size());

        System.out.println("Score maximal : "
                + quiz.calculateMaxScore(questions));

        System.out.println("Questions logiques : "
                + quiz.countByCategory(questions, "Logique"));

        System.out.println("Points par categorie : "
                + quiz.getPointsByCategory(questions));

        System.out.println("\n=== QUESTIONS FACILES ===");

        for (Question q : quiz.filterByDifficulty(
                questions, "Facile")) {
            q.displayQuestion();
        }

        System.out.println("\n=== TRI PAR POINTS ===");

        for (Question q : quiz.sortByPoints(questions)) {
            System.out.println(
                q.getCategory() + " : " + q.getPoints()
            );
        }
    }
}