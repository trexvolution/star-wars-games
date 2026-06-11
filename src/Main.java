import view.WindowContainer;
import view.MainMenuView;
import presenter.MenuPresenter;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Menjalankan UI di Event Dispatch Thread agar stabil
        SwingUtilities.invokeLater(() -> {
            try {
                // 1. Inisialisasi Kontainer Utama (JFrame)
                WindowContainer window = new WindowContainer();

                // 2. Inisialisasi View untuk Menu Utama
                MainMenuView menuView = new MainMenuView();

                // 3. Inisialisasi MenuPresenter (Otak navigasi menu)
                // MenuPresenter akan otomatis mengisi tabel data dari PlayerDAO
                new MenuPresenter(menuView, window);

                // 4. Masukkan Menu ke dalam Jendela dan tampilkan
                window.showView(menuView, "MENU");
                window.setVisible(true);
                
                System.out.println("Aplikasi Alien Shooter berhasil dijalankan.");
            } catch (Exception e) {
                System.err.println("Gagal menjalankan aplikasi: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}

/*
ngompile pertama :
javac -cp ".;../lib/mysql-connector-j-9.4.0.jar" Main.java database/*.java model/*.java view/*.java presenter/*.java

ngompile kedua :
java -cp ".;../lib/mysql-connector-j-9.4.0.jar" Main
*/