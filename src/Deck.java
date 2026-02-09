import java.util.ArrayList;

public class Deck {
    private ArrayList<Card> cards;

    public Deck(){
        cards = new ArrayList<>();
        createDeck();
    }

    private void createDeck() {
        for (int i = 0; i < 4; i++){
            Card.Suit suit = Card.Suit.values()[i];
            for (int j = 0; j < 13; j++){
                Card.Rank rank = Card.Rank.values()[j];
                cards.add(new Card(suit, rank));
            }
        }
    }

    public void shuffleCards() {
        for (int i = cards.size() - 1; i > 0; i--){
            int j = (int) (Math.random() * (i+1));
            Card temp = cards.get(i);
            cards.set(i, cards.get(j));
            Card set = cards.set(j, temp);
        }
    }

    
}
