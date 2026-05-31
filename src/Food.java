import java.awt.*;
import java.util.Random;

public class Food {

    private int x;
    private int y;

    private int tileSize;
    private int width;
    private int height;

    private Random random = new Random();

    public int getX() { return x; }
    public int getY() { return y; }

    public Food(int tileSize, int width, int height) {
        this.tileSize = tileSize;
        this.width = width;
        this.height = height;

        randomize();
    }
    public void randomize() {
        x = random.nextInt(width / tileSize);
        y = random.nextInt(height / tileSize);
    }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x * tileSize, y * tileSize, tileSize, tileSize);
    }
}
