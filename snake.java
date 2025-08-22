import javax.swing.JFrame;
import java.awt.Color;

class snake {
    public static void main(String[] args) {
        JFrame f = new JFrame("Snake Game");
        f.setExtendedState(JFrame.MAXIMIZED_BOTH);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        f.setBackground(Color.GRAY);
        Gamepanel gamepanel = new Gamepanel();
        f.add(gamepanel);
        gamepanel.requestFocusInWindow();
    }
}