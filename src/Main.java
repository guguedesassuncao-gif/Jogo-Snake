import javax.swing.JFrame;
public class Main {
    public static  void main(String[] args) {
        JFrame frame = new JFrame("Snake");
        GamePanel game = new GamePanel();
        frame.add(game);
        frame.pack();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);

        // Não iniciar automaticamente: use o menu (S = start)
        game.requestFocusInWindow();

    }
}