package com.retrokey.dao;

import com.retrokey.model.Player;
import com.retrokey.util.DBConnection;

import java.sql.*;

public class PlayerDAO {

    public Player getOrCreatePlayer(String username) {
        Player player = getPlayerByUsername(username);
        if (player == null) {
            addPlayer(new Player(username));
            player = getPlayerByUsername(username);
        }
        return player;
    }

    public Player getPlayerByUsername(String username) {
        String sql = "SELECT * FROM players WHERE username = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Player(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getTimestamp("created_at")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void addPlayer(Player player) {
        String sql = "INSERT INTO players (username) VALUES (?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, player.getUsername());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
