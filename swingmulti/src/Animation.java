import javax.swing.*;
import java.awt.event.*;
public class Animation extends JFrame implements ActionListener, Runnable {
    JButton start, stop;
    JLabel image, text;
    int x = 50, y = 50, direction = 0;
    boolean running = false;
    String messages[] = {"Welcome", "Enjoy", "Thanks", "Visit Again"};
    int index = 0;
    Thread thread;
    Animation() {
        setLayout(null);
        setSize(500, 400);

        image = new JLabel(new ImageIcon("image.png"));
        image.setBounds(x, y, 100, 100);
        add(image);

        text = new JLabel("Welcome");
        text.setBounds(200, 50, 200, 30);
        add(text);
        start = new JButton("Start");
        start.setBounds(100, 300, 100, 30);
        add(start);
        stop = new JButton("Stop");
        stop.setBounds(250, 300, 100, 30);
        add(stop);
        start.addActionListener(this);
        stop.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == start) {
            running = true;
            thread = new Thread(this);
            thread.start();
        } else {
            running = false;
        }
    }

    public void run() {
        while (running) {

            if (direction == 0) {
                x += 5;
                if (x >= 350) direction = 1;
            } else if (direction == 1) {
                y += 5;
                if (y >= 200) direction = 2;
            } else if (direction == 2) {
                x -= 5;
                if (x <= 50) direction = 3;
            } else {
                y -= 5;
                if (y <= 50) direction = 0;
            }
            image.setBounds(x, y, 100, 100);
            text.setText(messages[index]);
            index = (index + 1) % 4;

            try {
                Thread.sleep(10);
            } catch (Exception e) {
            }
        }
    }
    public static void main(String[] args) {
        new Animation();
    }
}