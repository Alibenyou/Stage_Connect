/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package filters;


/**
 *
 * @author ALI
 */



import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {
    "/dashboard-etudiant.jsp",
    "/dashboard-entreprise.jsp",
    "/profile.jsp",
    "/publier-offre.jsp",
    "/mes-offres.jsp",
    "/mes-candidatures.jsp",
    "/candidatures-recues.jsp",
    "/favoris.jsp"
})
public class AuthFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);
        
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);
        String loginURI = httpRequest.getContextPath() + "/login.jsp";
        
        boolean isLoginRequest = httpRequest.getRequestURI().equals(loginURI);
        boolean isLoginPage = httpRequest.getRequestURI().endsWith("login.jsp");
        
        if (isLoggedIn && (isLoginRequest || isLoginPage)) {
            // L'utilisateur est déjà connecté, rediriger vers le tableau de bord
            String userType = (String) session.getAttribute("userType");
            if ("etudiant".equals(userType)) {
                httpResponse.sendRedirect("dashboard-etudiant.jsp");
            } else {
                httpResponse.sendRedirect("dashboard-entreprise.jsp");
            }
        } else if (isLoggedIn || isLoginRequest) {
            // Continuer la requête
            chain.doFilter(request, response);
        } else {
            // Rediriger vers la page de connexion
            httpResponse.sendRedirect(loginURI);
        }
    }
    
    @Override
    public void destroy() {
    }
}