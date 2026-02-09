import java.util.ArrayList;

public class Player {
    String name;
    ArrayList<Card> hand;
    int balance;

    public Player(String name){
        this.name = name;
        this.hand = new ArrayList<>();
        this.balance = 1000; //Starting balance
    }

    public int getBalance(){
        return balance;
    }

    public boolean canBet(int amount){
        boolean b = amount > 0 && amount <= balance;
        return b;
    }

    public void bet(int amount){
        if (amount <= 0) return;
        balance -= amount;
    }

    public void win(int amount) {
        if (amount <= 0) return;
        balance += amount;
    }

    public void takeCard(Card card) {
        hand.add(card);
    }

    public void showHand() {
        System.out.println("\n" + name + "'s hand:");
        for (Card c : hand) {
            System.out.println("  " + c);
        }
        System.out.println("  Score: " + calculateScore());
    }

    public void showOneCard() {
        System.out.println("\n" + name + "'s hand:");
        if (!hand.isEmpty()) {
            System.out.println("  " + hand.get(0));
            System.out.println("  [Hidden card]");
        }
    }

    public int calculateScore() {
        int score = 0;
        int aces = 0;

        for (Card c : hand) {
            switch (c.getRank()) {
                case ACE:
                    aces++;
                    score += 11;
                    break;
                case TWO:
                    score += 2;
                    break;
                case THREE:
                    score += 3;
                    break;
                case FOUR:
                    score += 4;
                    break;
                case FIVE:
                    score += 5;
                    break;
                case SIX:
                    score += 6;
                    break;
                case SEVEN:
                    score += 7;
                    break;
                case EIGHT:
                    score += 8;
                    break;
                case NINE:
                    score += 9;
                    break;
                case TEN:
                case JACK:
                case QUEEN:
                case KING:
                    score += 10;
                    break;
            }
        }

        // Adjust for aces if sum is over 21
        while (score > 21 && aces > 0) {
            score -= 10;
            aces--;
        }

        return score;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Card> getHand() {
        return hand;
    }

    public void emptyHand() {
        hand.clear();
    }

}
