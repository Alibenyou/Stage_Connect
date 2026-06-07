/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;



/**
 *
 * @author ALI
 */



import dao.EtudiantDAO;
import dao.EntrepriseDAO;
import utils.EmailUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.UUID;

@WebServlet(name = "MdpOublieServlet", urlPatterns = {"/MdpOublieServlet"})
public class MdpOublieServlet extends HttpServlet {
    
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
        String userType = request.getParameter("userType");
        
        try {
            String resetToken = generateResetToken();
            boolean emailSent = false;
            
            if ("etudiant".equals(userType)) {
                // Vérifier si l'email existe pour un étudiant
                if (etudiantDAO.emailExists(email)) {
                    // Générer et sauvegarder le token de réinitialisation
                    etudiantDAO.saveResetToken(email, resetToken);
                    
                    // Envoyer l'email de réinitialisation
                    String resetLink = "http://localhost:8080/StageConnect/reset-password.jsp?token=" + resetToken + "&type=etudiant";
                    emailSent = EmailUtil.sendResetPasswordEmail(email, resetLink, "Étudiant");
                }
            } else if ("entreprise".equals(userType)) {
                // Vérifier si l'email existe pour une entreprise
                if (entrepriseDAO.emailExists(email)) {
                    // Générer et sauvegarder le token de réinitialisation
                    entrepriseDAO.saveResetToken(email, resetToken);
                    
                    // Envoyer l'email de réinitialisation
                    String resetLink = "http://localhost:8080/StageConnect/reset-password.jsp?token=" + resetToken + "&type=entreprise";
                    emailSent = EmailUtil.sendResetPasswordEmail(email, resetLink, "Entreprise");
                }
            }
            
            if (emailSent) {
                request.setAttribute("success", "Un email de réinitialisation a été envoyé à " + email);
            } else {
                request.setAttribute("error", "Aucun compte trouvé avec cette adresse email.");
            }
            
            request.getRequestDispatcher("forgot-password.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Une erreur est survenue : " + e.getMessage());
            request.getRequestDispatcher("forgot-password.jsp").forward(request, response);
        }
    }
    
    private String generateResetToken() {
        // Générer un token unique
        return UUID.randomUUID().toString();
    }
}