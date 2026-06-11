package presenter;

import database.playerDAO;
import view.MainMenuView;
import view.WindowContainer;
import javax.swing.JOptionPane;

public class MenuPresenter {
    private MainMenuView menuView;
    private WindowContainer container;
    private playerDAO playerDAO;

    public MenuPresenter(MainMenuView menuView, WindowContainer container) {
        this.menuView = menuView;
        this.container = container;
        this.playerDAO = new playerDAO();
        
        initBindings();
        refreshTable();
    }

    private void initBindings() {
        menuView.getBtnPlay().addActionListener(e -> {
            String username = menuView.getUsername();
            if (username.trim().isEmpty()) {
                JOptionPane.showMessageDialog(menuView, "Username harus diisi!");
                return;
            }
            startGame(username);
        });

        menuView.getBtnQuit().addActionListener(e -> System.exit(0));
    }

    private void startGame(String username) {
        // Berpindah ke GamePresenter
        gamePresenter gamePresenter = new gamePresenter(username, container);
        container.showView(gamePresenter.getArenaView(), "ARENA");
    }

    public void refreshTable() {
        Object[][] data = playerDAO.getAllPlayerData();
        menuView.setTableData(data);
    }
}