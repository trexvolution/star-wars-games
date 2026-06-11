package model;

import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class obstacle {
    private int x, y;
    private int width, height;
    private int health; // Ketahanan pelindung
    private boolean active;
    private Image image;

    public obstacle(int x, int y, int health, String imagePath) {
        this.x = x;
        this.y = y;
        this.health = health;
        this.active = true;

        ImageIcon icon = new ImageIcon(getClass().getResource(imagePath));
        this.image = icon.getImage();
        this.width = icon.getIconWidth();
        this.height = icon.getIconHeight();
    }

    /**
     * Mengurangi darah pelindung saat terkena peluru.
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health <= 0) {
            this.active = false;
        }
    }

    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isActive() { return active; }
    public Image getImage() { return image; }
    public int getHealth() { return health; }

    /**
     * Digunakan untuk deteksi tabrakan dengan peluru
     */
    public Rectangle getBounds() {
    // Sesuaikan 60, 60 dengan ukuran visual asteroid di GameArenaView
        return new Rectangle(x, y, 60, 60);
    }
}