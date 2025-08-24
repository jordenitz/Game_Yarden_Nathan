import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

// -------- Main window --------
public class Main {
    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 600;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Moving Player Demo");
            window.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setResizable(false);
            window.setLocationRelativeTo(null);
            window.setLayout(null);

            // left menu
            MenuPanel menuPanel = new MenuPanel(0, 0, WINDOW_WIDTH / 4, WINDOW_HEIGHT);
            window.add(menuPanel);
            ScenePanel scenePanel = new ScenePanel(menuPanel.getWidth(), 0, WINDOW_WIDTH * 3 / 4, WINDOW_HEIGHT);
            window.add(scenePanel);
            window.setVisible(true);

            }

    }

}