import java.awt.*;
import java.util.ArrayList;

public class Snake {
    private ArrayList<Point> body = new ArrayList<>();

    private int dx = 1;
    private int dy = 0;

    public Snake() {

        body.add(new Point(5, 5));
    }

    public boolean checkCollisionWithWalls(int width, int height) {
        Point head = body.get(0);
        return head.x < 0 || head.y < 0 || head.x >= width || head.y >= height;
    }

    public boolean checkCollisionWithSelf() {
        Point head = body.get(0);
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }



    public void move(boolean grow) {
        Point head = body.get(0);
        Point newHead = new Point(head.x + dx, head.y + dy);
        body.add(0, newHead);

        if (!grow) {
            body.remove(body.size() - 1); // só remove se não for crescer
        }
    }



    public boolean checkFood(Food food) {

        Point head = body.get(0);
        return head.x == food.getX() && head.y == food.getY();
    }

    public void draw(Graphics g, int tileSize) {

        g.setColor(Color.GREEN);
        for (Point p : body) {
            g.fillRect(p.x * tileSize, p.y * tileSize, tileSize, tileSize);

        }
    }

    public void setDirection(int x, int y) {

        dx = x;
        dy = y;
    }
}
