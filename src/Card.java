import java.util.Random;

public class Card {
    private final CardType type;

    public Card(CardType type) {
        this.type = type;
    }

    public CardType getType() {
        return type;
    }
}

class Deck {
    private final Random random = new Random();

    public Card draw() {
        int r = random.nextInt(10);
        if (r < 4) return new Card(CardType.MONSTER);
        else if (r < 7) return new Card(CardType.HEALING);
        else if (r == 9) return new Card(CardType.EXIT);
        else return new Card(CardType.EMPTY);
    }
}

