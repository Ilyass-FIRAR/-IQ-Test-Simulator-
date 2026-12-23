package model;

public class Question {


    private int id;
    private String statement;
    private String[] choices;
    private String correctAnswer;
    private String difficulty;
    private String category;
    private int points;

    public Question(int id, String statement,
                    String[] choices, String correctAnswer,
                    String difficulty, String category,
                    int points) {

        this.id = id;
        this.statement = statement;
        this.choices = choices.clone();
        this.correctAnswer = correctAnswer;
        this.difficulty = difficulty;
        this.category = category;
        this.points = points;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getStatement() {
        return statement;
    }

    public String[] getChoices() {
        return choices.clone();
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getCategory() {
        return category;
    }

    public int getPoints() {
        return points;
    }

    // Vérification de la réponse
    public boolean checkAnswer(String userAnswer) {
        return correctAnswer.equalsIgnoreCase(userAnswer);
    }
}