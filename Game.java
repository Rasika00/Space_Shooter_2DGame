import javax.swing.*;

public class Game {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Space Shooter");
            GamePanel panel = new GamePanel(frame);
            frame.add(panel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1270, 720);
            frame.setResizable(true);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

    panel.requestFocusInWindow();
        });
    }
}