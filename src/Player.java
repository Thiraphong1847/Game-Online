import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    private int hp = 10;
    private List<Card> hand = new ArrayList<>();

    public Player(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public int getHp() { return hp; }

    public void takeDamage(int dmg) {
        hp -= dmg;
        if (hp < 0) hp = 0;
    }

    public void heal(int amount) {
        hp += amount;
        if (hp > 10) hp = 10;
    }

    public void addItem(Card c) {
        hand.add(c);
    }

    public boolean useHealingItem() {
        for (Card c : hand) {
            if (c.getType() == CardType.HEALING) {
                heal(2);
                hand.remove(c);
                return true;
            }
        }
        return false;
    }
}
