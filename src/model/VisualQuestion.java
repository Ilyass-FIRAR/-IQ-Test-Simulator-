package model;

public class VisualQuestion extends Question {

    public VisualQuestion(int id, String statement,
                          String[] choices, String correctAnswer,
                          String difficulty, int points) {

        super(id, statement, choices, correctAnswer,
              difficulty, "Visuel", points);
    }

    @Override
    public void displayQuestion() {

        System.out.println("=== QUESTION VISUELLE ===");
        System.out.println("-------------------------");
        System.out.println(getStatement());
        System.out.println("-------------------------");

        String[] choices = getChoices();

        for (int i = 0; i < choices.length; i++) {
            System.out.println(
                (char) ('A' + i) + ". " + choices[i]
            );
        }
    }
}