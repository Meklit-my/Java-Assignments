import java.util.*;

public class Deck {

    private Stack<Card> cards = new Stack<>();

    public Deck() {
        String[] ranks = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};
        String[] suits = {"♠","♥","♦","♣"};

        for (String suit : suits)
            for (String rank : ranks)
                cards.push(new Card(rank, suit));

        Collections.shuffle(cards);
    }

    public Card deal() {
        return cards.pop();
    }
}