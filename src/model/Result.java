package model;

public class Result {

    private final Player player;
    private final int score;
    private final int maxScore;
    private final int correctAnswers;
    private final int totalQuestions;

    public Result(Player player, int score,
                  int maxScore, int correctAnswers,
                  int totalQuestions) {

        this.player = player;
        this.score = score;
        this.maxScore = maxScore;
        this.correctAnswers = correctAnswers;
        this.totalQuestions = totalQuestions;
    }

    public Player getPlayer() {
        return player;
    }

    public int getScore() {
        return score;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getWrongAnswers() {
        return totalQuestions - correctAnswers;
    }
}