package service;

//package swasthyasetu.service;

import java.sql.*;

public class AuthService {

    private Connection connection;

    public AuthService(Connection connection) {
        this.connection = connection;
    }

    public boolean login(String username, String password) {

        String query = "SELECT * FROM users WHERE username=? AND password=?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            return false;
        }
    }
}