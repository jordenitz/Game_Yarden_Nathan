import java.awt.*;

public class Player {
    public static final int SIZE = 40;
    private int x, y;

    public Player() {
        this.x = 0;
        this.y = 0;
    }

    public void paint(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(x, y, SIZE, SIZE);

    }

    public void moveRight() { x += 5; }
    public void moveLeft()  { x -= 5; }
    public void moveUp()    { y -= 5; }
    public void moveDown()  { y += 5; }

}
