package model;

import java.awt.*;
import javax.swing.ImageIcon;

public class bullet {
    private double x, y, velX, velY;
    private boolean active = true;
    private Image image;

    public bullet(int startX, int startY, int targetX, int targetY, int speed, String path) {
        this.x = startX;
        this.y = startY;
        this.image = new ImageIcon(getClass().getResource(path)).getImage();

        // Poin 9: Hitung arah peluru menuju target (Mouse)
        double angle = Math.atan2(targetY - startY, targetX - startX);
        this.velX = Math.cos(angle) * speed;
        this.velY = Math.sin(angle) * speed;
    }

    public void update() {
        x += velX;
        y += velY;
        if (x < 0 || x > 800 || y < 0 || y > 600) active = false;
    }

    public Rectangle getBounds() { return new Rectangle((int)x, (int)y, 10, 10); }
    public int getX() { return (int)x; }
    public int getY() { return (int)y; }
    public boolean isActive() { return active; }
}