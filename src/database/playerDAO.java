package database;

import model.player;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

public class playerDAO {

    public Object[][] getAllPlayerData() {
        List<Object[]> dataList = new ArrayList<>();
        try {
            dbconnector db = new dbconnector();
            // Menambahkan ORDER BY score DESC agar data terurut dari yang terbesar
            db.createQuery("SELECT username, score, missed_bullets, remaining_ammo FROM tbenefit ORDER BY score DESC");
            ResultSet rs = db.getResult();

            while (rs.next()) {
                dataList.add(new Object[]{
                    rs.getString("username"),
                    rs.getInt("score"),
                    rs.getInt("missed_bullets"),
                    rs.getInt("remaining_ammo")
                });
            }
            db.closeResult();
            db.closeConnection();
        } catch (Exception e) {
            System.err.println("Error PlayerDAO (getAll): " + e.getMessage());
        }
        return dataList.toArray(new Object[0][]);
    }

    public void saveGameResult(player p) {
        try {
            dbconnector db = new dbconnector();
            // Poin 2: SQL GREATEST memastikan skor hanya update jika lebih tinggi
            String sql = "INSERT INTO tbenefit (username, score, missed_bullets, remaining_ammo) " +
                     "VALUES ('" + p.getUsername() + "', " + p.getScore() + ", " + p.getMissed() + ", " + p.getAmmo() + ") " +
                     "ON DUPLICATE KEY UPDATE " +
                     "score = GREATEST(score, " + p.getScore() + "), " +
                     "missed_bullets = " + p.getMissed() + ", " +
                     "remaining_ammo = " + p.getAmmo();
            db.createUpdate(sql);
            db.closeConnection();
        } catch (Exception e) { e.printStackTrace(); }
    }
}