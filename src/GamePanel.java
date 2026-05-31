import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {

    private final int TILE_SIZE = 25;
    private final int WIDTH = 800;
    private final int HEIGHT = 600;

    private Thread gameThread;
    private boolean running = false;
    private boolean gameOver = false;

    private Snake snake = new Snake();
    private Food food = new Food(TILE_SIZE, WIDTH, HEIGHT);


    public GamePanel() {

        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.BLACK);

        this.setFocusable(true);

        Input input = new Input(this);
        this.addKeyListener(input);
    }

    public Snake getSnake() { return snake; }

    public void startGame() {
        if (running) return;
        running = true;
        gameOver = false;
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void restartGame() {
        running = false;
        try {
            if (gameThread != null) gameThread.join(100);
        } catch (InterruptedException e) {
            // ignore
        }
        snake = new Snake();
        food = new Food(TILE_SIZE, WIDTH, HEIGHT);
        gameOver = false;
        startGame();
    }

    public void quitGame() {
        System.exit(0);
    }

    @Override
    public void run() {
        while (running) {
            boolean ateFood = snake.checkFood(food);

            snake.move(ateFood);

            if (ateFood) {
                food.randomize();
            }

            // Verifica colisões só depois de mover
            if (snake.checkCollisionWithWalls(WIDTH / TILE_SIZE, HEIGHT / TILE_SIZE)
                    || snake.checkCollisionWithSelf()) {
                running = false;
                gameOver = true;

            }

            repaint();

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        // mostra menu quando parar
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        snake.draw(g, TILE_SIZE);
        food.draw(g);

        if (gameOver) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            FontMetrics fm = g.getFontMetrics();
            String msg = "GAME OVER";
            int x = (WIDTH - fm.stringWidth(msg)) / 2;
            int y = HEIGHT / 2;
            g.drawString(msg, x, y);

            // dica de menu
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            String hint = "Press R to Restart or Q to Quit";
            int hx = (WIDTH - g.getFontMetrics().stringWidth(hint)) / 2;
            g.drawString(hint, hx, y + 40);
        } else if (!running) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            String title = "SNAKE";
            int tx = (WIDTH - g.getFontMetrics().stringWidth(title)) / 2;
            int ty = HEIGHT / 2 - 40;
            g.drawString(title, tx, ty);

            g.setFont(new Font("Arial", Font.PLAIN, 20));
            String hint = "Press SPACE to Start, R to Restart, Q to Quit";
            int hx = (WIDTH - g.getFontMetrics().stringWidth(hint)) / 2;
            g.drawString(hint, hx, ty + 60);
        }
    }
}
