package model;

public class LogicQuestion extends Question {

    public LogicQuestion(int id, String statement,
            String[] choices, String correctAnswer,
            String difficulty, int points) {

        super(id, statement, choices, correctAnswer,
                difficulty, "Logique", points);
    }

    @Override
    public void displayQuestion() {

        System.out.println("=== QUESTION LOGIQUE ===");
        System.out.println(getStatement());

        String[] choices = getChoices();

        for (int i = 0; i < choices.length; i++) {

            char letter = (char) ('A' + i);

            String answer = choices[i];

            System.out.println(letter + ". " + answer);
        }
    }
}