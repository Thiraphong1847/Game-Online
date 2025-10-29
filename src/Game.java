import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class Game extends JFrame {
    public Game() {
        setSize(800, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        GamePanel gameP = new GamePanel();
        add(gameP);

        setVisible(true);
    }
}

class GamePanel extends JPanel {
    private final GameManager manager;
    private final JButton Draw, Use, EndTurn;

    public GamePanel() {
        setLayout(null);
        manager = new GameManager();

        setBackground(Color.decode("#ffffff"));

        int startX = 200;
        int y = 580;
        int width = 120;
        int height = 30;
        int spacing = 20;

        Draw = new JButton("จั่วไพ่");
        Draw.setFont(new Font("Tahoma", Font.PLAIN, 20));
        Draw.setBounds(startX, y, width, height);
        Draw.setBackground(Color.decode("#e8eaf6"));
        Draw.setForeground(Color.decode("#1a237e"));
        Draw.addActionListener((ActionEvent e) -> manager.drawCard());

        Use = new JButton("ใช้ไอเทม");
        Use.setFont(new Font("Tahoma", Font.PLAIN, 20));
        Use.setBounds(startX + width + spacing, y, width, height);
        Use.setBackground(Color.decode("#e8eaf6"));
        Use.setForeground(Color.decode("#1a237e"));
        Use.addActionListener((ActionEvent e) -> manager.useItem());

        EndTurn = new JButton("จบตา");
        EndTurn.setFont(new Font("Tahoma", Font.PLAIN, 20));
        EndTurn.setBounds(startX + (width + spacing) * 2, y, width, height);
        EndTurn.setBackground(Color.decode("#e8eaf6"));
        EndTurn.setForeground(Color.decode("#1a237e"));
        EndTurn.addActionListener((ActionEvent e) -> manager.endTurn());

        add(Draw);
        add(Use);
        add(EndTurn);

        new Timer(60, e -> {
            repaint();
            // ตรวจสอบ Game Over
            if (manager.isGameOver()) {
                Draw.setEnabled(false);
                Use.setEnabled(false);
                EndTurn.setEnabled(false);
            }
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        manager.draw(g);
    }
}

class GameManager {
    private List<Player> players;
    private int currentPlayerIndex;
    private Deck deck;
    private String message = "";
    private boolean gameOver = false;
    private String winner = "";

    // Animation Thread
    private int deckGlowAlpha = 0;
    private boolean glowIncreasing = true;

    public GameManager() {
        resetGame();
        startAnimationThread();
    }

    public void resetGame() {
        players = new ArrayList<>();
        players.add(new Player("Player A"));
        players.add(new Player("Player B"));
        players.add(new Player("Player C"));
        players.add(new Player("Player D"));
        currentPlayerIndex = 0;
        deck = new Deck();
        message = "เกมเริ่มต้นแล้ว!";
        gameOver = false;
        winner = "";
    }

    // Thread สำหรับ Animation ของ Deck
    private void startAnimationThread() {
        Thread animThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(50);
                    if (glowIncreasing) {
                        deckGlowAlpha += 5;
                        if (deckGlowAlpha >= 100) glowIncreasing = false;
                    } else {
                        deckGlowAlpha -= 5;
                        if (deckGlowAlpha <= 0) glowIncreasing = true;
                    }
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        animThread.setDaemon(true);
        animThread.start();
    }

    public void drawCard() {
        if (gameOver) return;

        Player player = getCurrentPlayer();
        Card card = deck.draw();
        message = player.getName() + " จั่วได้: " + card.getType().getName();

        switch (card.getType()) {
            case MONSTER -> {
                player.takeDamage(2);
                checkGameOver();
            }
            case HEALING -> player.addItem(card);
            case EXIT -> {
                winner = player.getName();
                message = player.getName() + " พบทางออกและชนะเกม!";
                gameOver = true;
            }
            default -> {}
        }
    }

    public void useItem() {
        if (gameOver) return;

        Player player = getCurrentPlayer();
        if (player.useHealingItem()) {
            message = player.getName() + " ใช้ไพ่ฟื้นฟูพลัง (+2 HP)";
        } else {
            message = "ไม่มีไพ่ฟื้นฟู!";
        }
    }

    public void endTurn() {
        if (gameOver) return;

        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();

        // ข้ามผู้เล่นที่ตายแล้ว
        int count = 0;
        while (getCurrentPlayer().getHp() <= 0 && count < players.size()) {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            count++;
        }

        message = "ถึงตาของ " + getCurrentPlayer().getName();
        checkGameOver();
    }

    private void checkGameOver() {
        // นับจำนวนผู้เล่นที่ยังมีชีวิต
        int alivePlayers = 0;
        Player lastAlive = null;

        for (Player p : players) {
            if (p.getHp() > 0) {
                alivePlayers++;
                lastAlive = p;
            }
        }

        if (alivePlayers == 1 && lastAlive != null) {
            winner = lastAlive.getName();
            message = lastAlive.getName() + " เป็นผู้รอดชีวิตคนสุดท้าย!";
            gameOver = true;
        } else if (alivePlayers == 0) {
            message = "ผู้เล่นทุกคนตาย! เกมจบ!";
            gameOver = true;
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    private Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public void draw(Graphics g) {
        g.setFont(new Font("Tahoma", Font.PLAIN, 16));
        g.drawString(message, 50, 50);

        // พื้นที่เด็คกลาง (มี Animation)
        Graphics2D g2d = (Graphics2D) g;

        // วาดเงา/แสงรอบ Deck
        g2d.setColor(new Color(255, 255, 100, deckGlowAlpha));
        g2d.fillRoundRect(290, 190, 220, 120, 25, 25);

        g2d.setColor(new Color(255, 180, 60));
        g2d.fillRoundRect(300, 200, 200, 100, 20, 20);
        g2d.setColor(Color.BLACK);
        g2d.drawString("Deck กลาง", 360, 250);
        g2d.drawString("(มี Animation)", 345, 270);

        // วาดผู้เล่น
        int[][] positions = {{100, 200}, {600, 200}, {350, 100}, {350, 400}};
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);

            // เปลี่ยนสีถ้าตายแล้ว
            if (p.getHp() <= 0) {
                g2d.setColor(Color.RED);
                g2d.drawString(p.getName() + " : 0 HP (ตาย)", positions[i][0], positions[i][1]);
            } else {
                g2d.setColor(Color.BLACK);
                g2d.drawString(p.getName() + " : " + p.getHp() + " HP", positions[i][0], positions[i][1]);
            }
        }

        if (!gameOver) {
            g2d.setColor(Color.BLACK);
            g2d.drawString("เทิร์นของ: " + getCurrentPlayer().getName(), 50, 80);
        } else {
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Tahoma", Font.BOLD, 24));
            g2d.drawString("เกมจบแล้ว!", 320, 500);
            if (!winner.isEmpty()) {
                g2d.drawString("ผู้ชนะ: " + winner, 300, 530);
            }
        }
    }
}