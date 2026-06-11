package model;

import model.SoundManager;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;

public class player {
    private String username;
    private int x, y, score, ammo, missed;
    private List<bullet> activeBullets = new ArrayList<>();
    private String bPath;
    private Image image;

    // Konstanta batas layar (asumsi window 800x600 dan size player 50x50)
    private final int MAX_X = 750; 
    private final int MAX_Y = 510; // Dikurangi lebih banyak karena ada bar judul (title bar) JFrame
    private final int MIN_VAL = 0;

    public player(String name, int x, int y, String img, String bPath) {
        this.username = name; 
        this.x = x; 
        this.y = y; 
        this.bPath = bPath;
        this.ammo = 0; 
        this.image = new ImageIcon(getClass().getResource(img)).getImage();
    }

    // Pergerakan WASD dengan pembatasan (Boundary Check)
    public void moveUp() { 
        if (y > MIN_VAL) y -= 10; 
    }
    
    public void moveDown() { 
        if (y < MAX_Y) y += 10; 
    }
    
    public void moveLeft() { 
        if (x > MIN_VAL) x -= 10; 
    }
    
    public void moveRight() { 
        if (x < MAX_X) x += 10; 
    }

    public void fire(int tx, int ty) {
        if (ammo > 0) {
            activeBullets.add(new bullet(x + 25, y + 25, tx, ty, 7, bPath));
            ammo--;

            // Putar suara tembakan
            SoundManager.playSound("/resources/shoot.wav");
        }
    }

    public void updateBullets() {
        activeBullets.removeIf(b -> { b.update(); return !b.isActive(); });
    }

    public void enemyKilled() { score += 100; }
    public void collectMissedBullet() { ammo++; missed++; }

    // Getters
    public String getUsername() { return username; }
    public int getScore() { return score; }
    public int getAmmo() { return ammo; }
    public int getMissed() { return missed; }
    public int getX() { return x; }
    public int getY() { return y; }
    public List<bullet> getActiveBullets() { return activeBullets; }
    public Rectangle getBounds() { return new Rectangle(x, y, 50, 50); }
}