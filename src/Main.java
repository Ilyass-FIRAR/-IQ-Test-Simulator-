
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        QuestionLogique q1 = new QuestionLogique(
            1,
            "Quelle est la suite : 2, 4, 6, 8, ?",
            "10",
            10
        );

        q1.afficherQuestion();
        System.out.print("Votre reponse : ");
        String reponse = sc.nextLine();

        if (q1.verifierReponse(reponse)) {
            System.out.println("Bonne reponse !");
        } else {
            System.out.println("fausse reponse !");
        }

        sc.close();
    }
}
