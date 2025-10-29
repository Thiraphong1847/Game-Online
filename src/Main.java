//ที่ขาด
// พิจารณาเพิ่ม Thread ที่ชัดเจนกว่า - ถ้าอาจารย์ต้องการเห็น Thread แบบชัดเจน คุณอาจเพิ่ม animation หรือ AI ที่ทำงานใน Thread แยก
// จัดการ Game Over - ยังไม่มีการจัดการเมื่อผู้เล่น HP = 0 หรือมีคนชนะ
// แสดง Hand ของผู้เล่น - ยังไม่มีการแสดงไพ่ที่ผู้เล่นถืออยู่บนหน้าจอ
// เงื่อนไขที่มีแล้ว การวาดโดยใช้ (Paint, PaintComponent) การทำงานแบบ Multi-Tasking (Thread)
// ขาด การเชื่อมต่อผ่านเครือข่าย (Client-Server)

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

class Main {
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setVisible(true);
    }
}
class Frame extends JFrame{
    JLabel label = new JLabel("เกมไพ่หลบหนี");
    JButton btn = new JButton("เริ่มเกม");
    JButton btn2 = new JButton("ออกจากเกม");

    public Frame (){
        setSize(800, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        getContentPane().setBackground(Color.decode("#3f51b5"));

        label.setFont(new Font("Tahoma", Font.BOLD, 40));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setForeground(Color.decode("#FFFFFF"));

        btn.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBackground(Color.decode("#e8eaf6"));
        btn.setForeground(Color.decode("#1a237e"));
        btn.setMaximumSize(new Dimension(200,100));

        btn2.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn2.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn2.setMaximumSize(new Dimension(200,100));
        btn2.setBackground(Color.decode("#e8eaf6"));
        btn2.setForeground(Color.decode("#1a237e"));


        add(Box.createVerticalStrut(150));
        add(label);
        add(Box.createVerticalStrut(100));
        add(btn);
        add(Box.createVerticalStrut(20));
        add(btn2);
        add(Box.createVerticalGlue());

        btn.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Game game = new Game();
                game.setVisible(true);
                Frame.this.setVisible(false);
            }
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
        });
        btn2.addMouseListener(new MouseListener() {
            @Override public void mouseClicked(MouseEvent e) {
                dispose();
            }
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
            @Override public void mouseEntered(MouseEvent e) {}
            @Override public void mouseExited(MouseEvent e) {}
        });
    }
}