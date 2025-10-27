
// ตัวแทนผู้เล่นในเกม

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private int hp;
    private List<Card> hand = new ArrayList<>();
    private boolean isSkipTurn = false;
    private boolean hasEscaped = false;

    public Player(String name) {
        this.name = name;
        this.hp = 10; // พลังชีวิตเริ่มต้น
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public List<Card> getHand() { return hand; }
    public boolean isSkipTurn() { return isSkipTurn; }
    public boolean hasEscaped() { return hasEscaped; }

    public void addCard(Card card) { hand.add(card); }

    public void loseHp(int amount) { hp -= amount; }
    public void heal(int amount) { hp += amount; }
    public void skipTurn() { isSkipTurn = true; }
    public void endTurn() { isSkipTurn = false; }
    public void escape() { hasEscaped = true; }

    @Override
    public String toString() {
        return name + " (HP: " + hp + ")";
    }

    public static void main(String[] args) {

    }
}