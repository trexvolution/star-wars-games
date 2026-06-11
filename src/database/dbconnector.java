package database;

import java.sql.*;

public class dbconnector {
    private String ConAddress = "jdbc:mysql://localhost:3306/db_game_space?user=root&password=";
    private Statement stmt = null;
    private ResultSet rs = null;
    private Connection conn = null;

    public dbconnector() throws Exception {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(ConAddress);
            conn.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);
        } catch(SQLException es) {
            throw es;
        }
    }

    public void createQuery(String Query) throws Exception {
        try {
            stmt = conn.createStatement();
            rs = stmt.executeQuery(Query);
        } catch(SQLException es) {
            throw es;
        }
    }

    public void createUpdate(String Query) throws Exception {
        try {
            stmt = conn.createStatement();
            stmt.executeUpdate(Query);
        } catch(SQLException es) {
            throw es;
        }
    }

    public ResultSet getResult() {
        return rs;
    }

    public void closeResult() throws Exception {
        if (rs != null) rs.close();
        if (stmt != null) stmt.close();
    }

    public void closeConnection() throws Exception {
        if (conn != null) conn.close();
    }
}