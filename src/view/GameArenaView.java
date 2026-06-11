package view;

import model.*;
import presenter.gamePresenter;
import javax.swing.*;
import java.awt.*;

public class GameArenaView extends JPanel {
    private gamePresenter presenter;
    private Image bgImage, playerImg, alienImg, bulletImg, obstacleImg;

    public GameArenaView(gamePresenter presenter) {
        this.presenter = presenter;
        
        // Memastikan Panel bisa menerima input keyboard
        this.setFocusable(true);
        this.requestFocusInWindow();
        
        // Load Assets
        try {
            bgImage = new ImageIcon(getClass().getResource("/resources/nebula.jpg")).getImage();
            playerImg = new ImageIcon(getClass().getResource("/resources/starship.png")).getImage();
            alienImg = new ImageIcon(getClass().getResource("/resources/alien.png")).getImage();
            bulletImg = new ImageIcon(getClass().getResource("/resources/bullet.png")).getImage();
            obstacleImg = new ImageIcon(getClass().getResource("/resources/asteroid.png")).getImage();
        } catch (Exception e) {
            System.err.println("Error Loading Images: Pastikan folder resources sudah benar.");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        // Aktifkan Antialiasing agar gambar & garis lebih halus
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. Gambar Background
        g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);

        player p = presenter.getPlayer();

        // 2. Gambar GARIS BIDIK (Laser Sight)
        // Digambar di bawah pesawat agar tidak menutupi gambar player
        if (!presenter.isPaused()) {
            g2d.setColor(new Color(255, 255, 255, 100)); // Putih Transparan
            float[] dash = {5f, 5f};
            g2d.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, dash, 0f));
            
            // Garis dari tengah player ke posisi mouse
            g2d.drawLine(p.getX() + 25, p.getY() + 25, presenter.getMouseX(), presenter.getMouseY());
            
            // Gambar lingkaran kecil di ujung kursor (Reticle)
            g2d.drawOval(presenter.getMouseX() - 5, presenter.getMouseY() - 5, 10, 10);
        }

        // 3. Gambar Player
        g.drawImage(playerImg, p.getX(), p.getY(), 50, 50, this);

        // 4. Gambar Obstacles (Asteroid)
        for (obstacle o : presenter.getObstacles()) {
            if (o.isActive()) {
                g.drawImage(obstacleImg, o.getX(), o.getY(), 60, 60, this);
            }
        }

        // 5. Gambar Enemies (Alien)
        for (enemy e : presenter.getEnemies()) {
            g.drawImage(alienImg, e.getX(), e.getY(), 50, 50, this);
            // Peluru Enemy
            for (bullet b : e.getEnemyBullets()) {
                g.drawImage(bulletImg, b.getX(), b.getY(), 10, 10, this);
            }
        }

        // 6. Gambar Peluru Player
        for (bullet b : p.getActiveBullets()) {
            g.drawImage(bulletImg, b.getX(), b.getY(), 10, 10, this);
        }

        // 7. Gambar UI (Skor & Amunisi)
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        
        // Menggunakan metode yang benar sesuai model player Anda
        g.drawString("Score: " + p.getScore(), 20, 30);
        g.drawString("Ammo: " + p.getAmmo(), 20, 55); 
        g.drawString("Missed (Ammo Source): " + p.getMissed(), 20, 80);

        // Overlay jika Pause
        if (presenter.isPaused()) {
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("PAUSED", getWidth()/2 - 60, getHeight()/2);
        }
    }
}