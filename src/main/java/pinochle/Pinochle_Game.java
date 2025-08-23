package pinochle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class Pinochle_Game {
    private static final String[] SUITS = {"♦", "♠", "♥", "♣"};
    private static final String[] RANKS = {
            "A", "10", "K", "Q", "J", "9"
    };

    private List<String> deck = new ArrayList<>();
    private List<Stack<String>> southHand = new ArrayList<>();
    private List<Stack<String>> westHand = new ArrayList<>();
    private List<Stack<String>> northHand = new ArrayList<>();
    private List<Stack<String>> eastHand = new ArrayList<>();


    public Pinochle_Game() {
        createDeck();
        shuffleDeck();
        dealHands();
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

    private void dealHands() {

    }

}
