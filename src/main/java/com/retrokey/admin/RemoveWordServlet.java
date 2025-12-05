package com.retrokey.admin;

import com.retrokey.dao.WordDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin/removeWord")
public class RemoveWordServlet extends HttpServlet {
    private WordDAO wordDAO = new WordDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("admin") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        String idStr = req.getParameter("id");
        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                wordDAO.removeWord(id);
            } catch (NumberFormatException e) {
                // Handle invalid ID
            }
        }
        resp.sendRedirect(req.getContextPath() + "/dashboard.jsp");
    }
}
