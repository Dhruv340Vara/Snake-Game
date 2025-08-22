import javax.swing.JPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.Timer;
import org.w3c.dom.css.RGBColor;

class Gamepanel extends JPanel implements ActionListener, KeyListener {
    boolean left = false;
    boolean right = true;
    boolean up = false;
    boolean down = false;
    boolean gameover = false;

    int[] sxp = new int[1000];
    int[] syp = new int[1000];

    int applex, appley;

    int length = 3;
    int moves = 0;
    int score = 0;
    int lastscore = 0;
    int bastscore = 0;

    Timer timer;
    int delay = 200;

    ImageIcon[] image = new ImageIcon[20];

    database db;

    Gamepanel() {
        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(delay, this);
        timer.start();
        sxp[0] = 350;
        syp[0] = 250;
        for (int i = 1; i <= length; i++) {
            sxp[i] = sxp[i - 1] - 25;
            syp[i] = syp[i - 1];
        }
        newapple();
        db=new database();
        int[] a=db.getdata();
        lastscore=a[0];
        bastscore=a[1];
    }

    public void paint(Graphics g) {
        for (int i = 0; i < 15; i++) {
            image[i] = new ImageIcon(getClass().getResource("image/" + i + ".png"));
        }

        int width = getWidth() - 509;

        g.setColor(Color.WHITE);
        g.drawRect(249, 20, width, 55);
        g.setColor(Color.BLUE);
        g.fillRect(250, 21, width - 1, 53);

        g.setColor(Color.WHITE);
        g.drawRect(249, 99, width, 576);
        g.setColor(new Color(171, 214, 67));
        g.fillRect(250, 100, width - 1, 575);

        int borderWidth = 2;
        int x = width / 2 + 190;
        int y = 65;
        g.setFont(new Font("Blackadder ITC", Font.ITALIC, 50));
        g.setColor(Color.BLACK);
        for (int offsetX = -borderWidth; offsetX <= borderWidth; offsetX++) {
            for (int offsetY = -borderWidth; offsetY <= borderWidth; offsetY++) {
                if (offsetX != 0 || offsetY != 0) {
                    g.drawString("Snake", x + offsetX, y + offsetY);
                }
            }
        }
        g.setColor(Color.WHITE);
        g.drawString("Snake", x, y);

        if (moves == 0) {
            sxp[0] = 350;
            syp[0] = 250;
            for (int i = 1; i <= length; i++) {
                sxp[i] = sxp[i - 1] - 25;
                syp[i] = syp[i - 1];
            }
        }
        sxp[length] = sxp[length - 1] - (sxp[length - 2] - sxp[length - 1]);
        syp[length] = syp[length - 1] - (syp[length - 2] - syp[length - 1]);
        for (int i = 1; i < length - 1; i++) {
            if ((syp[i + 1] - syp[i] == 25 && sxp[i - 1] - sxp[i + 1] == 25)
                    || (syp[i - 1] - syp[i] == 25 && sxp[i + 1] - sxp[i - 1] == 25)) {
                image[7].paintIcon(this, g, sxp[i], syp[i]);
            }
            if ((syp[i] - syp[i + 1] == 25 && sxp[i + 1] - sxp[i - 1] == 25)
                    || (syp[i] - syp[i - 1] == 25 && sxp[i - 1] - sxp[i + 1] == 25)) {
                image[6].paintIcon(this, g, sxp[i], syp[i]);
            }
            if ((syp[i - 1] - syp[i + 1] == 25 && sxp[i] - sxp[i + 1] == 25)
                    || (sxp[i] - sxp[i - 1] == 25 && syp[i + 1] - syp[i - 1] == 25)) {
                image[5].paintIcon(this, g, sxp[i], syp[i]);
            }
            if ((syp[i] - syp[i - 1] == 25 && sxp[i + 1] - sxp[i - 1] == 25)
                    || (sxp[i - 1] - sxp[i] == 25 && syp[i - 1] - syp[i + 1] == 25)) {
                image[8].paintIcon(this, g, sxp[i], syp[i]);
            }
            if (syp[i] == syp[i - 1] && syp[i] == syp[i + 1]) {
                image[13].paintIcon(this, g, sxp[i], syp[i]);
            }
            if (sxp[i] == sxp[i - 1] && sxp[i] == sxp[i + 1]) {
                image[14].paintIcon(this, g, sxp[i], syp[i]);
            }
        }
        if (sxp[length - 1] - sxp[length - 2] == 25) {
            image[10].paintIcon(this, g, sxp[length - 1], syp[length - 1]);
        }
        if (sxp[length - 2] - sxp[length - 1] == 25) {
            image[11].paintIcon(this, g, sxp[length - 1], syp[length - 1]);
        }
        if (syp[length - 1] - syp[length - 2] == 25) {
            image[12].paintIcon(this, g, sxp[length - 1], syp[length - 1]);
        }
        if (syp[length - 2] - syp[length - 1] == 25) {
            image[9].paintIcon(this, g, sxp[length - 1], syp[length - 1]);
        }
        if (left) {
            image[2].paintIcon(this, g, sxp[0], syp[0]);
        } else if (right) {
            image[3].paintIcon(this, g, sxp[0], syp[0]);
        } else if (up) {
            image[4].paintIcon(this, g, sxp[0], syp[0]);
        } else {
            image[1].paintIcon(this, g, sxp[0], syp[0]);
        }
        image[0].paintIcon(this, g, applex, appley);

        if (gameover) {
            g.setFont(new Font("arial", Font.PLAIN, 50));
            g.drawString("Game over...", 500, 300);
            g.setFont(new Font("arial", Font.PLAIN, 25));
            g.drawString("prass Enter to start Game", 500, 350);
        }
        g.setFont(new Font("arial", Font.PLAIN, 25));
        String Length= "Length=" + length;
        String Score="Score=" + (length - 3) * 25;
        String Lastscore= "Last Score="+lastscore;
        String Bastscore="Bast Score="+bastscore;

        g.drawString(Length, 900, 45);
        g.drawString(Score, 900, 70);
        g.drawString(Lastscore, 300, 45);
        g.drawString(Bastscore, 300, 70);
        g.dispose();
    }

    public void actionPerformed(ActionEvent e) {
        for (int i = length; i > 0; i--) {
            sxp[i] = sxp[i - 1];
            syp[i] = syp[i - 1];
        }
        if (left) {
            sxp[0] -= 25;
        } else if (right) {
            sxp[0] += 25;
        } else if (up) {
            syp[0] -= 25;
        } else if (down) {
            syp[0] += 25;
        } else {
        }
        if (sxp[0] < 50 && syp[0] < 50) {
            sxp[0] = 350;
            syp[0] = 250;
        }
        if (sxp[0] > 1075 && sxp[1] < sxp[0]) {
            sxp[0] = 250;
        }
        if (sxp[0] < 250 && sxp[1] > sxp[0]) {
            sxp[0] = 1075;
        }
        if (syp[0] > 650 && syp[1] < syp[0]) {
            syp[0] = 100;
        }
        if (syp[0] < 100 && syp[1] > syp[0]) {
            syp[0] = 650;
        }

        eat();
        body();
        repaint();
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_SPACE) {
            left = false;
            right = true;
            up = false;
            down = false;
            gameover = false;
            moves = 0;
            length = 3;
            timer.start();
            newapple();
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT && !right) {
            left = true;
            right = false;
            up = false;
            down = false;
            moves++;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && !left) {
            left = false;
            right = true;
            up = false;
            down = false;
            moves++;
        } else if (e.getKeyCode() == KeyEvent.VK_UP && !down) {
            left = false;
            right = false;
            up = true;
            down = false;
            moves++;
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN && !up) {
            left = false;
            right = false;
            up = false;
            down = true;
            moves++;
        } else {
            System.out.println(e.getKeyChar());
        }
    }

    public void keyReleased(KeyEvent e) {
    }

    public void keyTyped(KeyEvent e) {
    }

    void eat() {
        if (sxp[0] == applex && syp[0] == appley) {
            length++;
            score=(length-3)*25;
            delay = 200 - ((int) (length / 5) * 10);
            timer.setDelay(delay);
            newapple();
            repaint();
        }
    }

    void newapple() {
        applex = ((int) (Math.random() * 31) + 11) * 25;
        appley = ((int) (Math.random() * 20) + 5) * 25;
        for (int i = 0; i < length; i++) {
            if (sxp[i] == applex && syp[i] == appley) {
                newapple();
            }
        }
    }

    void body() {
        for (int i = 1; i < length; i++) {
            if (sxp[i] == sxp[0] && syp[i] == syp[0]) {
                timer.stop();
                gameover = true;
                db.setdata(score);
            }
        }
    }
}
