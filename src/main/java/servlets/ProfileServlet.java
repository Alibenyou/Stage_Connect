/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;


/**
 *
 * @author ALI
 */


import beans.Etudiant;
import beans.Entreprise;
import dao.EtudiantDAO;
import dao.EntrepriseDAO;
import utils.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    private EtudiantDAO etudiantDAO;
    private EntrepriseDAO entrepriseDAO;

    @Override
    public void init() throws ServletException {
        etudiantDAO = new EtudiantDAO();
        entrepriseDAO = new EntrepriseDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String action = request.getParameter("action");
        String userType = (String) session.getAttribute("userType");

        if ("update".equals(action)) {
            if ("etudiant".equals(userType)) {
                updateEtudiantProfile(request, response, session);
            } else if ("entreprise".equals(userType)) {
                updateEntrepriseProfile(request, response, session);
            }
        } else if ("changePassword".equals(action)) {
            changePassword(request, response, session);
        }
    }

    private void updateEtudiantProfile(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws ServletException, IOException {
        Long userId = (Long) session.getAttribute("userId");

        String telephone = request.getParameter("telephone");
        String filiere = request.getParameter("filiere");
        String niveau = request.getParameter("niveau");

        try {
            Etudiant etudiant = etudiantDAO.findById(userId);
            if (etudiant == null) {
                request.setAttribute("error", "Étudiant introuvable.");
                request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
                return;
            }
            etudiant.setTelephone(telephone);
            etudiant.setFiliere(filiere);
            etudiant.setNiveau(niveau);

            boolean success = etudiantDAO.update(etudiant);

            if (success) {
                session.setAttribute("user", etudiant);
                request.setAttribute("success", "Profil mis à jour avec succès !");
            } else {
                request.setAttribute("error", "Erreur lors de la mise à jour du profil.");
            }

            request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur : " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
        }
    }

    private void updateEntrepriseProfile(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws ServletException, IOException {
        Long userId = (Long) session.getAttribute("userId");

        String telephone = request.getParameter("telephone");
        String ville = request.getParameter("ville");
        String contactPrincipal = request.getParameter("contactPrincipal");

        try {
            Entreprise entreprise = entrepriseDAO.findById(userId);
            if (entreprise == null) {
                request.setAttribute("error", "Entreprise introuvable.");
                request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
                return;
            }
            entreprise.setTelephone(telephone);
            entreprise.setVille(ville);
            entreprise.setContactPrincipal(contactPrincipal);

            boolean success = entrepriseDAO.update(entreprise);

            if (success) {
                session.setAttribute("user", entreprise);
                request.setAttribute("success", "Profil mis à jour avec succès !");
            } else {
                request.setAttribute("error", "Erreur lors de la mise à jour du profil.");
            }

            request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur : " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
        }
    }

    private void changePassword(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws ServletException, IOException {

        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        if (!newPassword.equals(confirmPassword)) {
            request.setAttribute("error", "Les nouveaux mots de passe ne correspondent pas !");
            request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
            return;
        }

        try {
            String userType = (String) session.getAttribute("userType");
            Long userId = (Long) session.getAttribute("userId");
            boolean success = false;

            if ("etudiant".equals(userType)) {
                Etudiant etudiant = etudiantDAO.findById(userId);
                if (etudiant == null) {
                    request.setAttribute("error", "Étudiant introuvable.");
                    request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
                    return;
                }
                if (!PasswordUtil.checkPassword(currentPassword, etudiant.getPassword())) {
                    request.setAttribute("error", "Mot de passe actuel incorrect !");
                    request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
                    return;
                }
                String newHash = PasswordUtil.hashPassword(newPassword);
                success = etudiantDAO.updatePassword(userId, newHash);

            } else if ("entreprise".equals(userType)) {
                Entreprise entreprise = entrepriseDAO.findById(userId);
                if (entreprise == null) {
                    request.setAttribute("error", "Entreprise introuvable.");
                    request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
                    return;
                }
                if (!PasswordUtil.checkPassword(currentPassword, entreprise.getPassword())) {
                    request.setAttribute("error", "Mot de passe actuel incorrect !");
                    request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
                    return;
                }
                String newHash = PasswordUtil.hashPassword(newPassword);
                success = entrepriseDAO.updatePassword(userId, newHash);
            }

            if (success) {
                request.setAttribute("success", "Mot de passe changé avec succès !");
            } else {
                request.setAttribute("error", "Erreur lors du changement de mot de passe.");
            }

            request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur : " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/vues/profile.jsp").forward(request, response);
        }
    }
}