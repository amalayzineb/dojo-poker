package game;

import java.util.*;

public class Main {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Game game = new Game();
        Deck deck = new Deck();

        System.out.println("/////// Partie de Dojo Poker ///////");

        // Lecture des deux mains via le Main
        String main1Str = readValidHand(sc, 1,deck);
        String main2Str = readValidHand(sc, 2,deck);

        // Conversion en objets Hand
        Hand hand1 = game.stringToHand(main1Str);
        Hand hand2 = game.stringToHand(main2Str);

        // On injecte dans le jeu
        game = new Game(hand1, hand2);

        // Comparaison et affichage du gagnant
        System.out.println("\nMain 1 : " + hand1);
        System.out.println("Main 2 : " + hand2);
        System.out.println("\n" + game.getWinningCombination());
    }




    /** Lecture et validation d'une main au clavier */
    public static String readValidHand(Scanner sc, int numHand, Deck deck) {
        String hand;
        boolean validSyntax;
        boolean validCards = false;

        do {
            System.out.print("Main " + numHand + " – entrez votre main : ");
            hand = sc.nextLine().trim();
            validSyntax = verifyStringHand(hand);
            if (!validSyntax) System.out.println("Format invalide, veuillez réessayer.\n");
            else {
                validCards = verifyNoDuplicates(hand,deck);
                if(!validCards)
                {System.out.println("Vous avez une carte en double, veuillez réessayer.\n");}
            }
        } while (!validSyntax || !validCards);

        return hand;
    }



    /** Validation de la syntaxe d'une main saisie */
    public static boolean verifyStringHand(String hand) {
        ArrayList<String> validValues = new ArrayList<>(Arrays.asList("2", "3", "4", "5", "6", "7", "8", "9", "10", "V", "D", "R", "A"));
        ArrayList<String> validColors = new ArrayList<>(Arrays.asList("Tr", "Co", "Ca", "Pi"));

        String[] cards = hand.split("\\s+");
        if (cards.length != 5) return false;

        for (String card : cards) {
            String valuePart;
            String colorPart;

            if (card.startsWith("10")) {
                valuePart = "10";
                colorPart = card.substring(2);
            } else {
                valuePart = card.substring(0, 1);
                colorPart = card.substring(1);
            }

            if (!validValues.contains(valuePart) || !validColors.contains(colorPart))
                return false;
        }
        return true;
    }



    /** Validation de l'unicité des cartes des mains saisies */
    public static boolean verifyNoDuplicates(String hand, Deck deck) {

        Game tempGame = new Game();
        Hand tempHand = tempGame.stringToHand(hand);
        Deck tempDeck = new Deck(new ArrayList<>(deck.getCardsDeck()));

        for (Card card : tempHand.getCards()) {
            if (!tempDeck.drawCard(card)){
                return false;
            }
        }
        deck.setCardsDeck(tempDeck.getCardsDeck());
        return true;

    }
}
