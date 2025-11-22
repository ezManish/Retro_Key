package com.retrokey.dao;

import com.retrokey.model.GameResult;
import com.retrokey.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GameResultDAO {

    public void saveGameResult(GameResult result) {
        String sql = "INSERT INTO game_results (player_id, score, accuracy) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, result.getPlayerId());
            pstmt.setInt(2, result.getScore());
            pstmt.setDouble(3, result.getAccuracy());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<GameResult> getTopScores(int limit) {
        List<GameResult> results = new ArrayList<>();
        String sql = "SELECT * FROM game_results ORDER BY score DESC LIMIT ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, limit);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    results.add(new GameResult(
                            rs.getInt("id"),
                            rs.getInt("player_id"),
                            rs.getInt("score"),
                            rs.getDouble("accuracy"),
                            rs.getTimestamp("played_at")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }
}
