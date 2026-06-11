package presenter;

import model.*;
import database.playerDAO;
import view.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.sound.sampled.Clip;

public class gamePresenter {
    private player player;
    private List<enemy> enemies = new ArrayList<>();
    private List<obstacle> obstacles = new ArrayList<>();
    private WindowContainer container;
    private GameArenaView arenaView;
    private javax.swing.Timer gameLoop;
    private boolean isPaused = false, isGameOver = false;
    
    // Referensi untuk musik agar bisa dihentikan saat Game Over
    private Clip bgmClip;

    // Variabel posisi mouse untuk membidik
    private int mouseX, mouseY;

    // Variabel Kontrol Kesulitan
    private int spawnRate = 4000; 
    private int spawnThreshold = 15;
    private int maxEnemies = 4; 

    public gamePresenter(String username, WindowContainer container) {
        this.container = container;
        
        // 1. Inisialisasi Player (Akurasi bidikan diperbaiki di dalam model.player)
        this.player = new player(username, 400, 300, "/resources/starship.png", "/resources/bullet.png");
        this.arenaView = new GameArenaView(this);
        
        // 2. Spawn Obstacles (Asteroid)
        Random r = new Random();
        for(int i=0; i<6; i++) {
            obstacles.add(new obstacle(r.nextInt(700), r.nextInt(400) + 50, 10, "/resources/asteroid.png"));
        }

        // 3. Putar Musik Background (Looping)
        // Pastikan SoundManager sudah ada di package model
        bgmClip = SoundManager.playBackgroundMusic("/resources/bgm.wav");

        setupControls();
        startGameLoop();
    }

    private void setupControls() {
        // Kontrol Pergerakan WASD & Pause
        arenaView.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) isPaused = !isPaused;
                
                if (!isPaused && !isGameOver) {
                    switch(e.getKeyCode()) {
                        case KeyEvent.VK_W -> player.moveUp();
                        case KeyEvent.VK_S -> player.moveDown();
                        case KeyEvent.VK_A -> player.moveLeft();
                        case KeyEvent.VK_D -> player.moveRight();
                    }
                }
            }
        });

        // Kontrol Klik Mouse untuk Tembak
        arenaView.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!isPaused && !isGameOver) {
                    // Logic suara tembakan dipanggil di dalam player.fire()
                    player.fire(e.getX(), e.getY());
                }
            }
        });

        // Kontrol Gerakan Mouse untuk Membidik
        arenaView.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
            }
            @Override
            public void mouseDragged(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
            }
        });
    }

    private void startGameLoop() {
        gameLoop = new javax.swing.Timer(16, e -> {
            if (!isPaused && !isGameOver) update();
            arenaView.repaint();
        });
        gameLoop.start();
    }

    private void update() {
        // Update posisi peluru player
        player.updateBullets();
        
        // 1. Logika Spawn Musuh
        if (enemies.size() < maxEnemies && new Random().nextInt(spawnRate) < spawnThreshold) { 
            enemies.add(new enemy(new Random().nextInt(700), 0, "/resources/alien.png", "/resources/bullet.png"));
        }

        // 2. Deteksi Peluru Player vs Obstacle
        player.getActiveBullets().removeIf(pb -> {
            for (obstacle ob : obstacles) {
                if (ob.isActive() && pb.getBounds().intersects(ob.getBounds())) {
                    ob.takeDamage(1); 
                    return true; 
                }
            }
            return false;
        });

        // 3. Update AI Musuh & Deteksi Tabrakan
        Iterator<enemy> enemyIterator = enemies.iterator();
        while (enemyIterator.hasNext()) {
            enemy en = enemyIterator.next();
            en.follow(player.getX(), player.getY()); 

            // Musuh menembak secara random
            if (new Random().nextInt(150) < 1) en.fire(player.getX(), player.getY());

            // Check Peluru Player -> Musuh
            boolean enemyHit = false;
            Iterator<bullet> bIt = player.getActiveBullets().iterator();
            while (bIt.hasNext()) {
                bullet b = bIt.next();
                if (b.getBounds().intersects(en.getBounds())) {
                    player.enemyKilled();
                    bIt.remove();
                    enemyHit = true;
                    break;
                }
            }

            if (enemyHit) {
                enemyIterator.remove();
                continue;
            }

            // Check Peluru Musuh
            en.getEnemyBullets().removeIf(eb -> {
                eb.update();
                // Peluru musuh terhalang batu
                for (obstacle ob : obstacles) {
                    if (ob.isActive() && eb.getBounds().intersects(ob.getBounds())) return true;
                }
                // Peluru musuh mengenai player -> GAME OVER
                if (eb.getBounds().intersects(player.getBounds())) {
                    gameOver();
                    return true;
                }
                
                // Jika peluru musuh keluar layar (meleset), player dapat amunisi
                if (!eb.isActive()) { 
                    player.collectMissedBullet(); 
                    return true; 
                }
                return false;
            });
            
            // Cek jika badan musuh menabrak player
            if (en.getBounds().intersects(player.getBounds())) gameOver();
        }
    }

    private void gameOver() {
        if (isGameOver) return; // Mencegah double trigger
        
        isGameOver = true;
        gameLoop.stop();
        
        // Berhentikan Musik saat mati
        if (bgmClip != null && bgmClip.isRunning()) {
            bgmClip.stop();
        }

        // Simpan skor ke Database
        new playerDAO().saveGameResult(player);
        
        JOptionPane.showMessageDialog(arenaView, "GAME OVER!\nUsername: " + player.getUsername() + "\nFinal Score: " + player.getScore());
        
        // Kembali ke Main Menu
        MainMenuView mv = new MainMenuView();
        new MenuPresenter(mv, container);
        container.showView(mv, "MENU");
    }

    // Getters untuk View
    public GameArenaView getArenaView() { return arenaView; }
    public player getPlayer() { return player; }
    public List<enemy> getEnemies() { return enemies; }
    public List<obstacle> getObstacles() { return obstacles; }
    public int getMouseX() { return mouseX; }
    public int getMouseY() { return mouseY; }
    public boolean isPaused() { return isPaused; }
}