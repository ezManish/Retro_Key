package com.retrokey.dao;

import com.retrokey.model.Word;
import com.retrokey.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WordDAO {

    public void addWord(Word word) {
        String sql = "INSERT INTO words (word, difficulty) VALUES (?, ?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, word.getText());
            pstmt.setString(2, word.getDifficulty().name());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void removeWord(int id) {
        String sql = "DELETE FROM words WHERE id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Word> getWordsByDifficulty(Word.Difficulty difficulty) {
        List<Word> words = new ArrayList<>();
        String sql = "SELECT * FROM words WHERE difficulty = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, difficulty.name());
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    words.add(new Word(
                            rs.getInt("id"),
                            rs.getString("word"),
                            Word.Difficulty.valueOf(rs.getString("difficulty"))
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return words;
    }
    
    public List<Word> getAllWords() {
        List<Word> words = new ArrayList<>();
        String sql = "SELECT * FROM words";
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                words.add(new Word(
                        rs.getInt("id"),
                        rs.getString("word"),
                        Word.Difficulty.valueOf(rs.getString("difficulty"))
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return words;
    }
}
