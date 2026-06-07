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
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@WebServlet(name = "ResetPasswordServlet", urlPatterns = {"/ResetPasswordServlet"})
public class ResetPasswordServlet extends HttpServlet {
    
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
        
        String token = request.getParameter("token");
        String userType = request.getParameter("userType");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");
        
        // Vérifier que les mots de passe correspondent
        if (!newPassword.equals(confirmPassword)) {
            request.setAttribute("error", "Les mots de passe ne correspondent pas !");
            request.getRequestDispatcher("reset-password.jsp?token=" + token + "&type=" + userType)
                   .forward(request, response);
            return;
        }
        
        try {
            // Hasher le nouveau mot de passe
            String hashedPassword = hashPassword(newPassword);
            boolean success = false;
            
            if ("etudiant".equals(userType)) {
                success = etudiantDAO.resetPassword(token, hashedPassword);
            } else if ("entreprise".equals(userType)) {
                success = entrepriseDAO.resetPassword(token, hashedPassword);
            }
            
            if (success) {
                request.setAttribute("success", "Votre mot de passe a été réinitialisé avec succès. Vous pouvez maintenant vous connecter.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Token invalide ou expiré. Veuillez faire une nouvelle demande.");
                request.getRequestDispatcher("forgot-password.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Une erreur est survenue lors de la réinitialisation.");
            request.getRequestDispatcher("forgot-password.jsp").forward(request, response);
        }
    }
    
    private String hashPassword(String password) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes());
        StringBuilder hexString = new StringBuilder();
        
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        
        return hexString.toString();
    }
}