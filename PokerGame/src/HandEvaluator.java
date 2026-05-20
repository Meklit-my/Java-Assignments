import java.util.*;

public class HandEvaluator {

    public static String evaluate(List<Card> hand) {
        Map<Integer, Integer> valueCounts = new HashMap<>();
        Map<String, Integer> suitCounts = new HashMap<>();
        List<Integer> values = new ArrayList<>();

        for (Card card : hand) {
            int v = card.getValue();
            valueCounts.put(v, valueCounts.getOrDefault(v, 0) + 1);
            suitCounts.put(card.suit, suitCounts.getOrDefault(card.suit, 0) + 1);
            values.add(v);
        }

        Collections.sort(values);

        boolean flush = suitCounts.size() == 1;
        boolean straight = (values.get(4) - values.get(0) == 4) && valueCounts.size() == 5;
        int pairs = 0, threeOfAKind = 0, fourOfAKind = 0;

        for (int count : valueCounts.values()) {
            if (count == 2) pairs++;
            if (count == 3) threeOfAKind++;
            if (count == 4) fourOfAKind++;
        }

        if (flush && straight) return "Straight Flush";
        if (fourOfAKind == 1) return "Four of a Kind";
        if (threeOfAKind == 1 && pairs == 1) return "Full House";
        if (flush) return "Flush";
        if (straight) return "Straight";
        if (threeOfAKind == 1) return "Three of a Kind";
        if (pairs == 2) return "Two Pair";
        if (pairs == 1) return "One Pair";
        return "High Card";
    }

    public static int getHandRank(String hand) {
        String[] ranks = {
                "High Card", "One Pair", "Two Pair",
                "Three of a Kind", "Straight", "Flush",
                "Full House", "Four of a Kind", "Straight Flush"
        };
        for (int i = 0; i < ranks.length; i++)
            if (ranks[i].equals(hand)) return i;
        return 0;
    }
}