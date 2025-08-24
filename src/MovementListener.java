import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MovementListener implements KeyListener {
    private ScenePanel scenePanel;

    public MovementListener(ScenePanel scenePanel) {
        this.scenePanel = scenePanel;
    }

        public void keyPressed(KeyEvent e) {  //איזה כפתור נלחץ
            switch (e.getKeyCode()) {
                case KeyEvent.VK_RIGHT ->this.scenePanel.getPlayer().moveRight();
                case KeyEvent.VK_LEFT  -> this.scenePanel.getPlayer().moveLeft();
                case KeyEvent.VK_UP    -> this.scenePanel.getPlayer().moveUp();
                case KeyEvent.VK_DOWN  -> this.scenePanel.getPlayer().moveDown();
            }
    }


        public void keyReleased(KeyEvent e) { }
                switch (e.getKeyCode()) {
        case KeyEvent.VK_RIGHT -> this.scenePanel.getPlayer().moveRight();
        case KeyEvent.VK_LEFT  -> this.scenePanel.getPlayer().moveLeft();
        case KeyEvent.VK_UP    -> this.scenePanel.getPlayer().moveUp();
        case KeyEvent.VK_DOWN  -> this.scenePanel.getPlayer().moveDown();
    }
}


