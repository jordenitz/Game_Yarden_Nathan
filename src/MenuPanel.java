import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    public MenuPanel(int x, int y, int width, int height) {
        setBounds(x, y, width, height);
        setLayout(new GridLayout(4, 1));

        JLabel text = new JLabel("Press a button", SwingConstants.CENTER);
        JButton button1 = new JButton("1");
        JButton button2 = new JButton("2");
        JButton button3 = new JButton("3");
        this.add(text);
        this.add(button1);
        this.add(button2);
        this.add(button3);

    }
}
