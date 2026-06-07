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
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;


@WebServlet(name = "RegisterServlet", urlPatterns = {"/RegisterServlet"})


public class RegisterServlet extends HttpServlet {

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
        System.out.println("=== RegisterServlet doPost called ===");
        String userType = request.getParameter("userType");

        if ("etudiant".equals(userType)) {
            System.out.println("Registering as student...");
            registerEtudiant(request, response);
        } else if ("entreprise".equals(userType)) {
            System.out.println("Registering as enterprise...");
            registerEntreprise(request, response);
        }else {
              System.out.println("Unknown userType: " + userType);
              request.setAttribute("error", "Type d'utilisateur non spécifié.");
              request.getRequestDispatcher("register-etudiant.jsp").forward(request, response);
        }
    }

    private void registerEtudiant(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String matricule = request.getParameter("matricule");
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String telephone = request.getParameter("telephone");
        String email = request.getParameter("email");
        String filiere = request.getParameter("filiere");
        String niveau = request.getParameter("niveau");
        String password = request.getParameter("password");

        try {
            if (etudiantDAO.emailExists(email)) {
                request.setAttribute("error", "Cette adresse email est déjà utilisée !");
                request.getRequestDispatcher("register-etudiant.jsp").forward(request, response);
                return;
            }

            if (etudiantDAO.matriculeExists(matricule)) {
                request.setAttribute("error", "Ce matricule est déjà utilisé !");
                request.getRequestDispatcher("register-etudiant.jsp").forward(request, response);
                return;
            }

            // Hachage BCrypt
            String hashedPassword = PasswordUtil.hashPassword(password);

            Etudiant etudiant = new Etudiant();
            etudiant.setMatricule(matricule);
            etudiant.setNom(nom);
            etudiant.setPrenom(prenom);
            etudiant.setTelephone(telephone);
            etudiant.setEmail(email);
            etudiant.setFiliere(filiere);
            etudiant.setNiveau(niveau);
            etudiant.setPassword(hashedPassword);
            etudiant.setDateInscription(new Date());

            boolean success = etudiantDAO.save(etudiant);

            if (success) {
                request.setAttribute("success", "Inscription réussie ! Vous pouvez maintenant vous connecter.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Erreur lors de l'inscription. Veuillez réessayer.");
                request.getRequestDispatcher("register-etudiant.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Une erreur est survenue : " + e.getMessage());
            request.getRequestDispatcher("register-etudiant.jsp").forward(request, response);
        }
    }

    private void registerEntreprise(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String raisonSociale = request.getParameter("raisonSociale");
        String secteur = request.getParameter("secteur");
        String ville = request.getParameter("ville");
        String telephone = request.getParameter("telephone");
        String emailContact = request.getParameter("emailContact");
        String contactPrincipal = request.getParameter("contactPrincipal");
        String password = request.getParameter("password");
        String datePartenariat = request.getParameter("datePartenariat");

        try {
            if (entrepriseDAO.emailExists(emailContact)) {
                request.setAttribute("error", "Cette adresse email est déjà utilisée !");
                request.getRequestDispatcher("register-entreprise.jsp").forward(request, response);
                return;
            }

            String hashedPassword = PasswordUtil.hashPassword(password);

            Entreprise entreprise = new Entreprise();
            entreprise.setRaisonSociale(raisonSociale);
            entreprise.setSecteur(secteur);
            entreprise.setVille(ville);
            entreprise.setTelephone(telephone);
            entreprise.setEmailContact(emailContact);
            entreprise.setContactPrincipal(contactPrincipal);
            entreprise.setPassword(hashedPassword);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date datePart = sdf.parse(datePartenariat);
            entreprise.setPartenaireDepuis(datePart);

            entreprise.setDateInscription(new Date());
            entreprise.setStatut("ACTIF");

            boolean success = entrepriseDAO.save(entreprise);

            if (success) {
                request.setAttribute("success", "Inscription réussie ! Votre partenariat commence aujourd'hui. Vous pouvez maintenant vous connecter.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Erreur lors de l'inscription. Veuillez réessayer.");
                request.getRequestDispatcher("register-entreprise.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Une erreur est survenue : " + e.getMessage());
            request.getRequestDispatcher("register-entreprise.jsp").forward(request, response);
        }
    }
}