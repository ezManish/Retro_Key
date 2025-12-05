package com.retrokey.admin;

import com.retrokey.dao.WordDAO;
import com.retrokey.model.Word;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin/addWord")
public class AddWordServlet extends HttpServlet {
    private WordDAO wordDAO = new WordDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("admin") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        String wordText = req.getParameter("word");
        String difficultyStr = req.getParameter("difficulty");

        if (wordText != null && !wordText.trim().isEmpty() && difficultyStr != null) {
            try {
                Word.Difficulty difficulty = Word.Difficulty.valueOf(difficultyStr);
                Word word = new Word(wordText.toUpperCase(), difficulty);
                wordDAO.addWord(word);
            } catch (IllegalArgumentException e) {
                // Handle invalid difficulty
            }
        }
        resp.sendRedirect(req.getContextPath() + "/dashboard.jsp");
    }
}
