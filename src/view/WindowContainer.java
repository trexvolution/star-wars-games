package view;

import javax.swing.*;
import java.awt.*;

public class WindowContainer extends JFrame {
    private CardLayout cardLayout;
    private JPanel rootPanel;

    public WindowContainer() {
        // Pengaturan dasar Jendela
        setTitle("Alien Shooter - Task Edition");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Muncul di tengah layar
        setResizable(false);

        // Menggunakan CardLayout untuk menumpuk panel
        cardLayout = new CardLayout();
        rootPanel = new JPanel(cardLayout);

        add(rootPanel);
    }

    /**
     * Metode untuk menambahkan dan menampilkan panel tertentu
     * @param panel JPanel yang ingin ditampilkan (Menu atau Arena)
     * @param name Nama unik untuk identitas panel tersebut
     */
    public void showView(JPanel panel, String name) {
        rootPanel.add(panel, name);
        cardLayout.show(rootPanel, name);
        
        // Sangat penting agar keyboard listener bekerja
        panel.requestFocusInWindow();
        
        // Refresh tampilan
        revalidate();
        repaint();
    }
}