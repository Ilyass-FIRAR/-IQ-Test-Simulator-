package model;

public class MathQuestion extends Question {

    public MathQuestion(int id, String statement,
                        String[] choices, String correctAnswer,
                        String difficulty, int points) {

        super(id, statement, choices, correctAnswer,
              difficulty, "Mathematiques", points);
    }

    @Override
    public void displayQuestion() {

        System.out.println("=== QUESTION MATHEMATIQUE ===");
        System.out.println(getStatement());

        String[] choices = getChoices();

        for (int i = 0; i < choices.length; i++) {
            System.out.println(
                (char) ('A' + i) + ". " + choices[i]
            );
        }
    }
}