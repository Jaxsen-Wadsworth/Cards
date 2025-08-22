package test;

import java.util.*;

public class Solitaire {
    private static final String[] SUITS = {"♠", "♥", "♦", "♣"};
    private static final String[] RANKS = {
            "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"
    };

    private List<String> deck = new ArrayList<>();
    private List<Stack<String>> tableau = new ArrayList<>();

    public Solitaire() {
        createDeck();
        shuffleDeck();
        dealTableau();
    }

    private void createDeck() {
        for (String suit : SUITS) {
            for (String rank : RANKS) {
                deck.add(rank + suit);
            }
        }
    }

    private void shuffleDeck() {
        Collections.shuffle(deck);
    }

    private void dealTableau() {
        for (int i = 0; i < 7; i++) {
            Stack<String> pile = new Stack<>();
            for (int j = 0; j <= i; j++) {
                pile.push(deck.remove(0));
            }
            tableau.add(pile);
        }
    }

//    public void displayTableau() {
//        System.out.println("Tableau:");
//        for (int i = 0; i < tableau.size(); i++) {
//            System.out.print("Pile " + (i + 1) + ": ");
//            for (String card : tableau.get(i)) {
//                System.out.print(card + " ");
//            }
//            System.out.println();
//        }
//    }
public void displayTableau() {
    // Find the tallest pile
    int maxHeight = tableau.stream().mapToInt(Stack::size).max().orElse(0);

    // Print rows of cards
    for (int row = 0; row < maxHeight; row++) {
        for (Stack<String> pile : tableau) {
            if (pile.size() > row) {
                System.out.print(pile.get(row) + "\t");
            } else {
                System.out.print("\t");
            }
        }
        System.out.println();
    }
}


    public void moveCard(int fromPile, int toPile) {
        if (fromPile < 1 || fromPile > 7 || toPile < 1 || toPile > 7) {
            System.out.println("Invalid pile numbers.");
            return;
        }

        Stack<String> source = tableau.get(fromPile - 1);
        Stack<String> destination = tableau.get(toPile - 1);

        if (source.isEmpty()) {
            System.out.println("Source pile is empty.");
            return;
        }

        String card = source.pop();
        destination.push(card);
        System.out.println("Moved " + card + " from Pile " + fromPile + " to Pile " + toPile);
    }

    public static void main(String[] args) {
        Solitaire game = new Solitaire();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            game.displayTableau();
            System.out.print("Enter move (from to), or 'exit': ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) break;

            String[] parts = input.split(" ");
            if (parts.length == 2) {
                try {
                    int from = Integer.parseInt(parts[0]);
                    int to = Integer.parseInt(parts[1]);
                    game.moveCard(from, to);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Use numbers.");
                }
            } else {
                System.out.println("Invalid format. Use: fromPile toPile");
            }
        }

        scanner.close();
        System.out.println("Game ended.");
    }
}

