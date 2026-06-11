package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainMenuView extends JPanel {
    private JTextField txtUsername;
    private JButton btnPlay, btnQuit;
    private JTable dataTable;
    private DefaultTableModel tableModel;
    private Image bgImage;

    public MainMenuView() {
        // Menggunakan GridBagLayout agar komponen bisa diatur posisinya di tengah
        setLayout(new GridBagLayout());
        try {
            bgImage = new ImageIcon(getClass().getResource("/resources/nebula.jpg")).getImage();
        } catch (Exception e) { System.err.println("BG Image missing"); }
        initComponent();
    }

    private void initComponent() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Jarak antar komponen
        gbc.gridx = 0;

        // 1. Judul Game
        JLabel lblTitle = new JLabel("Hide-Seek Challenge");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 45));
        lblTitle.setForeground(Color.YELLOW);
        gbc.gridy = 0;
        add(lblTitle, gbc);

        // 2. Panel Input Username
        JPanel inputPanel = new JPanel();
        inputPanel.setOpaque(false);
        JLabel lblUser = new JLabel("Username: ");
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("Arial", Font.PLAIN, 18));
        txtUsername = new JTextField(15);
        inputPanel.add(lblUser);
        inputPanel.add(txtUsername);
        gbc.gridy = 1;
        add(inputPanel, gbc);

        // 3. Panel Tombol
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        btnPlay = new JButton("START GAME");
        btnQuit = new JButton("QUIT");
        btnPlay.setPreferredSize(new Dimension(120, 40));
        btnQuit.setPreferredSize(new Dimension(100, 40));
        buttonPanel.add(btnPlay);
        buttonPanel.add(btnQuit);
        gbc.gridy = 2;
        add(buttonPanel, gbc);

        // 4. Tabel Skor (Hanya Username & Score)
        String[] columns = {"Username", "High Score"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        dataTable = new JTable(tableModel);
        dataTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        dataTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = dataTable.getSelectedRow();
                if (row != -1) {
                    txtUsername.setText(dataTable.getValueAt(row, 0).toString());
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(dataTable);
        scrollPane.setPreferredSize(new Dimension(400, 150));
        gbc.gridy = 3;
        add(scrollPane, gbc);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImage != null) g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
    }

    public String getUsername() { return txtUsername.getText(); }
    public JButton getBtnPlay() { return btnPlay; }
    public JButton getBtnQuit() { return btnQuit; }

    public void setTableData(Object[][] data) {
        tableModel.setRowCount(0);
        for (Object[] row : data) {
            // Hanya memasukkan Username (indeks 0) dan Score (indeks 1) ke tabel
            tableModel.addRow(new Object[]{row[0], row[1]});
        }
    }
}