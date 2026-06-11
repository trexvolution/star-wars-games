package model;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;

public class enemy {
    private int x, y;
    private List<bullet> enemyBullets = new ArrayList<>();
    private Image image;
    private String bPath;

    public enemy(int x, int y, String imgPath, String bPath) {
        this.x = x; this.y = y; this.bPath = bPath;
        this.image = new ImageIcon(getClass().getResource(imgPath)).getImage();
    }

    // Poin 6: AI Mengejar Player
    public void follow(int pX, int pY) {
        if (x < pX) x += 1; else if (x > pX) x -= 1;
        if (y < pY) y += 1; else if (y > pY) y -= 1;
    }

    public void fire(int pX, int pY) {
        enemyBullets.add(new bullet(x + 20, y + 20, pX, pY, 5, bPath));
    }

    public List<bullet> getEnemyBullets() { return enemyBullets; }
    public Rectangle getBounds() { return new Rectangle(x, y, 40, 40); }
    public int getX() { return x; }
    public int getY() { return y; }
}