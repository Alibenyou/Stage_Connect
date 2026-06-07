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


@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})


public class LoginServlet extends HttpServlet {

    private EtudiantDAO etudiantDAO;
    private EntrepriseDAO entrepriseDAO;

    @Override
    public void init() throws ServletException {
        etudiantDAO = new EtudiantDAO();
        entrepriseDAO = new EntrepriseDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");   // mot de passe en clair
        String userType = request.getParameter("userType");
        String rememberMe = request.getParameter("rememberMe");

        try {
            if ("etudiant".equals(userType)) {
                loginEtudiant(request, response, email, password, rememberMe);
            } else if ("entreprise".equals(userType)) {
                loginEntreprise(request, response, email, password, rememberMe);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur de connexion : " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    private void loginEtudiant(HttpServletRequest request, HttpServletResponse response,
                               String email, String password, String rememberMe)
            throws ServletException, IOException {
        try {
            Etudiant etudiant = etudiantDAO.findByEmail(email);

            if (etudiant != null && PasswordUtil.checkPassword(password, etudiant.getPassword())) {
                // Connexion réussie
                HttpSession session = request.getSession();
                session.setAttribute("user", etudiant);
                session.setAttribute("userType", "etudiant");
                session.setAttribute("userId", etudiant.getId());
                session.setAttribute("userName", etudiant.getPrenom() + " " + etudiant.getNom());

                // "Se souvenir de moi"
                if ("on".equals(rememberMe)) {
                    Cookie emailCookie = new Cookie("userEmail", email);
                    Cookie typeCookie = new Cookie("userType", "etudiant");
                    emailCookie.setMaxAge(30 * 24 * 60 * 60);
                    typeCookie.setMaxAge(30 * 24 * 60 * 60);
                    response.addCookie(emailCookie);
                    response.addCookie(typeCookie);
                }

                 request.getRequestDispatcher("/WEB-INF/vues/dashboard-etudiant.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Email ou mot de passe incorrect !");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur : " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    private void loginEntreprise(HttpServletRequest request, HttpServletResponse response,
                                 String email, String password, String rememberMe)
            throws ServletException, IOException {
        try {
            Entreprise entreprise = entrepriseDAO.findByEmail(email);

            if (entreprise != null && PasswordUtil.checkPassword(password, entreprise.getPassword())) {

                // Vérifier si le compte est actif
                if (!"ACTIF".equals(entreprise.getStatut())) {
                    request.setAttribute("error", "Votre compte n'est pas encore activé. Contactez l'administrateur.");
                    request.getRequestDispatcher("login.jsp").forward(request, response);
                    return;
                }

                // Connexion réussie
                HttpSession session = request.getSession();
                session.setAttribute("user", entreprise);
                session.setAttribute("userType", "entreprise");
                session.setAttribute("userId", entreprise.getId());
                session.setAttribute("userName", entreprise.getRaisonSociale());

                // "Se souvenir de moi"
                if ("on".equals(rememberMe)) {
                    Cookie emailCookie = new Cookie("userEmail", email);
                    Cookie typeCookie = new Cookie("userType", "entreprise");
                    emailCookie.setMaxAge(30 * 24 * 60 * 60);
                    typeCookie.setMaxAge(30 * 24 * 60 * 60);
                    response.addCookie(emailCookie);
                    response.addCookie(typeCookie);
                }

                 request.getRequestDispatcher("/WEB-INF/vues/dashboard-entreprise.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Email ou mot de passe incorrect !");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur : " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}