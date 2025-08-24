import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;

public class ScenePanel extends JPanel {
    public Player player;

    public ScenePanel(int x, int y, int width, int height) {
        this.setBounds(x, y, width, height);
        this.setLayout(null);
        this.player = new Player();
        this.mainGameLoop();
    }

    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        this.player.paint(graphics);
        graphics.fillRect(200, 100, 50, 70);
        this.repaint();
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
        }
        this.setFocusable(true);
        this.requestFocus();
        this.addKeyListener(new MovementListener(this.));
        while (true){
           this.repaint();
    }
}).start();

}

public void paintComponent (Graphics graphics){
    super.paintComponent(g);
    this.player.paint(g)
}

