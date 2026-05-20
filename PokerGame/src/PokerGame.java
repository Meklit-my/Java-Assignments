import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
public class PokerGame {

    static JLabel player1Cards = new JLabel();
    static JLabel player2Cards = new JLabel();
    static JLabel player1Hand = new JLabel();
    static JLabel player2Hand = new JLabel();
    static JLabel resultLabel = new JLabel();

    public static void main(String[] args) {
        JFrame window = new JFrame("Poker Game");
        window.setSize(600, 400);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new GridLayout(5, 1));

        player1Cards.setHorizontalAlignment(JLabel.CENTER);
        player2Cards.setHorizontalAlignment(JLabel.CENTER);
        player1Hand.setHorizontalAlignment(JLabel.CENTER);
        player2Hand.setHorizontalAlignment(JLabel.CENTER);
        resultLabel.setHorizontalAlignment(JLabel.CENTER);

        player1Cards.setFont(new Font("Arial", Font.PLAIN, 20));
        player2Cards.setFont(new Font("Arial", Font.PLAIN, 20));
        player1Hand.setFont(new Font("Arial", Font.BOLD, 14));
        player2Hand.setFont(new Font("Arial", Font.BOLD, 14));
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        resultLabel.setForeground(new Color(39, 174, 96));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(26, 82, 118));
        JLabel title = new JLabel("♠ Poker Game ♥", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        topPanel.add(title);

        JButton dealButton = new JButton("Deal Cards");
        dealButton.setFont(new Font("Arial", Font.BOLD, 15));
        dealButton.setBackground(new Color(39, 174, 96));
        dealButton.setForeground(Color.WHITE);
        dealButton.setFocusPainted(false);

        JPanel p1Panel = new JPanel(new GridLayout(2, 1));
        p1Panel.setBackground(new Color(244, 246, 247));
        p1Panel.setBorder(BorderFactory.createTitledBorder("Player 1"));
        p1Panel.add(player1Cards);
        p1Panel.add(player1Hand);

        JPanel p2Panel = new JPanel(new GridLayout(2, 1));
        p2Panel.setBackground(new Color(244, 246, 247));
        p2Panel.setBorder(BorderFactory.createTitledBorder("Player 2"));
        p2Panel.add(player2Cards);
        p2Panel.add(player2Hand);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(resultLabel, BorderLayout.CENTER);
        bottomPanel.add(dealButton, BorderLayout.EAST);

        window.add(topPanel);
        window.add(p1Panel);
        window.add(p2Panel);
        window.add(bottomPanel);
        window.setVisible(true);

        dealButton.addActionListener(e -> dealCards());
    }

    static void dealCards() {
        Deck deck = new Deck();

        List<Card> hand1 = new ArrayList<>();
        List<Card> hand2 = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            hand1.add(deck.deal());
            hand2.add(deck.deal());
        }

        String h1 = HandEvaluator.evaluate(hand1);
        String h2 = HandEvaluator.evaluate(hand2);

        player1Cards.setText(cardsToString(hand1));
        player2Cards.setText(cardsToString(hand2));
        player1Hand.setText("Hand: " + h1);
        player2Hand.setText("Hand: " + h2);

        int rank1 = HandEvaluator.getHandRank(h1);
        int rank2 = HandEvaluator.getHandRank(h2);

        if (rank1 > rank2) resultLabel.setText(" Player 1 Wins!");
        else if (rank2 > rank1) resultLabel.setText(" Player 2 Wins!");
        else resultLabel.setText(" It's a Tie!");
    }

    static String cardsToString(List<Card> hand) {
        StringBuilder sb = new StringBuilder();
        for (Card card : hand)
            sb.append("[").append(card).append("] ");
        return sb.toString();
    }
}