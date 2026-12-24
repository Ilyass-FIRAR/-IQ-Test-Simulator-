package service;

import model.Question;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class QuizService {

    // filtrer les questions par difficulté
    public List<Question> filterByDifficulty(List<Question> questions, String difficulty) {
        return questions.stream()
                .filter(q -> q.getDifficulty()
                .equalsIgnoreCase(difficulty))
                .toList();
    }

    // Calculer le SCore maximal
    public int calculateMaxScore(List<Question> questions) {

        return questions.stream()
                .mapToInt(q -> q.getPoints())
                .sum();
    }

    // Trier les questions par points décroissants
    public List<Question> sortByPoints(List<Question> questions) {

        return questions.stream()
                .sorted((q1, q2) ->
                Integer.compare(q2.getPoints(),q1.getPoints()))
                .toList();
    }

    // Compter les questions par catégorie
    public long countByCategory(List<Question> questions, String category) {
        return questions.stream()
                .filter(q -> q.getCategory()
                .equalsIgnoreCase(category))
                .count();
    }

    // Calculer les points disponibles par catégorie
    public Map<String, Integer> getPointsByCategory(List<Question> questions) {
        return questions.stream()
                .collect(Collectors.groupingBy(
                    q -> q.getCategory(),
                    Collectors.summingInt(q -> q.getPoints())
                ));
    }
}