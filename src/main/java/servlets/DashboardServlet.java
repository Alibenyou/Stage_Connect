/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import dao.NotificationDAO;
import beans.Notification;
import java.util.List;

/**
 *
 * @author ALI
 */
@WebServlet(name = "DashboardServlet", urlPatterns = {"/dashboard"})

public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userType") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String userType = (String) session.getAttribute("userType");
        String targetPage;

        if ("etudiant".equals(userType)) {
            targetPage = "/WEB-INF/vues/dashboard-etudiant.jsp";
            Long userId = (Long) session.getAttribute("userId");
            NotificationDAO notificationDAO = new NotificationDAO();
            try {
                List<Notification> notifications = notificationDAO.findByEtudiantId(userId);
                int nonLues = notificationDAO.countNonLues(userId);
                // Stocker en session
                session.setAttribute("notifications", notifications);
                session.setAttribute("nonLues", nonLues);
                System.out.println("DEBUG: Session stockée - " + notifications.size() + " notifications.");
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if ("entreprise".equals(userType)) {
            targetPage = "/WEB-INF/vues/dashboard-entreprise.jsp";
            // Vous pourrez charger des données spécifiques ici plus tard.

        } else {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // Empêcher la mise en cache
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        request.getRequestDispatcher(targetPage).forward(request, response);
    }
}