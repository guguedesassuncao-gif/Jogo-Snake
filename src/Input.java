import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Input implements KeyListener {

    private GamePanel panel;
    public Input(GamePanel panel) {
        this.panel = panel;
    }

    @Override
    public void keyPressed(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_W:
                panel.getSnake().setDirection(0, -1);
                break;

            case KeyEvent.VK_S:
                panel.getSnake().setDirection(0, 1);
                break;

            case KeyEvent.VK_A:
                panel.getSnake().setDirection(-1, 0);
                break;

            case KeyEvent.VK_D:
                panel.getSnake().setDirection(1, 0);
                break;

            case KeyEvent.VK_SPACE:
                panel.startGame();
                break;

            case KeyEvent.VK_R:
                panel.restartGame();
                break;

            case KeyEvent.VK_Q:
                panel.quitGame();
                break;

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}

