package game;

/**
 * Compare deux mains de poker selon leur rang.
 *
 * Le comparateur utilise HandEvaluator pour calculer le rang numérique de chaque main, puis les compare :
 *  1 si la première main est plus forte.
 * -1 si la seconde main est plus forte.
 *  0 si les deux mains sont équivalentes.
 */

public class HandComparator {
    private final HandEvaluator evaluator; // évaluateur de main

    public HandComparator() {
        this.evaluator = new HandEvaluator();
    }

    public int compare(Hand hand1, Hand hand2) {
        evaluator.evaluate(hand1);
        evaluator.evaluate(hand2);

        int rank1 = hand1.getRank();
        int rank2 = hand2.getRank();

        if (rank1 > rank2) return 1;
        else if (rank1 < rank2) return -1;
        return 0;
    }
}
