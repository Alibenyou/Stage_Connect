/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;



/**
 *
 * @author ALI
 */

import beans.OffreStage;
import beans.Candidature;
import dao.OffreStageDAO;
import dao.CandidatureDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.io.File;
import jakarta.servlet.annotation.MultipartConfig;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import jakarta.servlet.http.Part;
import beans.Notification;
import dao.NotificationDAO;

@WebServlet(name = "OffreServlet", urlPatterns = {"/OffreServlet"})

@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2 MB en mémoire avant écriture sur disque
    maxFileSize = 1024 * 1024 * 10,       // 10 MB max par fichier
    maxRequestSize = 1024 * 1024 * 50     // 50 MB max pour la requête entière
)

public class OffreServlet extends HttpServlet {

    private OffreStageDAO offreDAO;
    private CandidatureDAO candidatureDAO;

    @Override
    public void init() throws ServletException {
        offreDAO = new OffreStageDAO();
        candidatureDAO = new CandidatureDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list":
                afficherListeOffres(request, response);
                break;
            case "detail":
                afficherDetailOffre(request, response);
                break;
            case "publier":
                afficherFormulairePublication(request, response);
                break;
            case "mesOffres":
                afficherMesOffres(request, response);
                break;
            case "candidaturesRecues":
                afficherCandidaturesRecues(request, response);
                break;
            case "retenirCandidature":
                retenirCandidature(request, response);
                break;
            case "refuserCandidature":
                refuserCandidature(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/OffreServlet?action=list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("publier".equals(action)) {
            publierOffre(request, response);
        } else if ("postuler".equals(action)) {
            postulerOffre(request, response);
        }
    }

    // Afficher toutes les offres actives
    private void afficherListeOffres(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<OffreStage> offres = offreDAO.findAllActives();
            request.setAttribute("offres", offres);
            // Affichage du message flash (succès candidature par ex.)
            HttpSession session = request.getSession(false);
            if (session != null && session.getAttribute("success") != null) {
                request.setAttribute("success", session.getAttribute("success"));
                session.removeAttribute("success");
            }
            request.getRequestDispatcher("/WEB-INF/vues/offres.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur lors du chargement des offres.");
            request.getRequestDispatcher("/WEB-INF/vues/offres.jsp").forward(request, response);
        }
    }

    // Afficher le détail d'une offre + formulaire de candidature (si étudiant connecté)
    private void afficherDetailOffre(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long offreId = Long.parseLong(request.getParameter("id"));
        try {
            OffreStage offre = offreDAO.findById(offreId);
            if (offre == null) {
                response.sendRedirect(request.getContextPath() + "/OffreServlet?action=list");
                return;
            }
            request.setAttribute("offre", offre);

            // Vérifier si l'utilisateur est un étudiant connecté
            HttpSession session = request.getSession(false);
            if (session != null && "etudiant".equals(session.getAttribute("userType"))) {
                Long etudiantId = (Long) session.getAttribute("userId");
                boolean dejaPostule = candidatureDAO.hasAlreadyApplied(etudiantId, offreId);
                request.setAttribute("dejaPostule", dejaPostule);
            }

            // Récupération du message flash (postuler)
            if (session != null && session.getAttribute("success") != null) {
                request.setAttribute("success", session.getAttribute("success"));
                session.removeAttribute("success");
            }
            if (session != null && session.getAttribute("error") != null) {
                request.setAttribute("error", session.getAttribute("error"));
                session.removeAttribute("error");
            }

            request.getRequestDispatcher("/WEB-INF/vues/detail-offre.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/OffreServlet?action=list");
        }
    }

    // Afficher le formulaire de publication (entreprise uniquement)
    private void afficherFormulairePublication(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"entreprise".equals(session.getAttribute("userType"))) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/vues/publier-offre.jsp").forward(request, response);
    }

    // Publier une nouvelle offre
    private void publierOffre(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"entreprise".equals(session.getAttribute("userType"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        Long entrepriseId = (Long) session.getAttribute("userId");
        String titre = request.getParameter("titre");
        String description = request.getParameter("description");
        int dureeMois = Integer.parseInt(request.getParameter("duree_mois"));
        BigDecimal remuneration = new BigDecimal(request.getParameter("remuneration_fcfa"));
        String dateLimiteStr = request.getParameter("date_limite");
        int nbPostes = Integer.parseInt(request.getParameter("nb_postes"));

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date dateLimite = sdf.parse(dateLimiteStr);

            OffreStage offre = new OffreStage();
            offre.setEntrepriseId(entrepriseId);
            offre.setTitre(titre);
            offre.setDescription(description);
            offre.setDureeMois(dureeMois);
            offre.setRemunerationFcfa(remuneration);
            offre.setDateLimite(dateLimite);
            offre.setNbPostes(nbPostes);

            boolean success = offreDAO.save(offre);
            if (success) {
                // Message flash en session + redirection PRG
                session.setAttribute("success", "Offre publiée avec succès !");
                response.sendRedirect(request.getContextPath() + "/OffreServlet?action=mesOffres");
            } else {
                request.setAttribute("error", "Erreur lors de la publication.");
                request.getRequestDispatcher("/WEB-INF/vues/publier-offre.jsp").forward(request, response);
            }
        } catch (ParseException e) {
            request.setAttribute("error", "Format de date invalide.");
            request.getRequestDispatcher("/WEB-INF/vues/publier-offre.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur : " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/vues/publier-offre.jsp").forward(request, response);
        }
    }

    // Afficher les offres de l'entreprise connectée
    private void afficherMesOffres(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"entreprise".equals(session.getAttribute("userType"))) {
            response.sendRedirect("login.jsp");
            return;
        }
        Long entrepriseId = (Long) session.getAttribute("userId");
        try {
            List<OffreStage> offres = offreDAO.findByEntrepriseId(entrepriseId);
            request.setAttribute("offres", offres);

            // Affichage du message flash (publication réussie)
            if (session.getAttribute("success") != null) {
                request.setAttribute("success", session.getAttribute("success"));
                session.removeAttribute("success");
            }

            request.getRequestDispatcher("/WEB-INF/vues/mes-offres.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/dashboard");
        }
    }

    // Postuler à une offre (étudiant)
    private void postulerOffre(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    HttpSession session = request.getSession(false);
    if (session == null || !"etudiant".equals(session.getAttribute("userType"))) {
        response.sendRedirect("login.jsp");
        return;
    }

    Long etudiantId = (Long) session.getAttribute("userId");
    Long offreId = Long.parseLong(request.getParameter("offreId"));

    try {
        // Vérifier déjà postulé
        if (candidatureDAO.hasAlreadyApplied(etudiantId, offreId)) {
            session.setAttribute("error", "Vous avez déjà postulé à cette offre.");
            response.sendRedirect(request.getContextPath() + "/OffreServlet?action=detail&id=" + offreId);
            return;
        }

        Candidature candidature = new Candidature();
        candidature.setEtudiantId(etudiantId);
        candidature.setOffreId(offreId);
        candidature.setDateCandidature(new Date());

        // Traitement du CV
        Part cvPart = request.getPart("cvFilename");
        if (cvPart != null && cvPart.getSize() > 0) {
            byte[] cvBytes = readPartBytes(cvPart);
            candidature.setCvData(cvBytes);
            candidature.setCvNom(getFileName(cvPart));
        }

        // Traitement de la lettre de motivation (upload fichier)
        Part lettrePart = request.getPart("lettreMotivation");
        if (lettrePart != null && lettrePart.getSize() > 0) {
            byte[] lettreBytes = readPartBytes(lettrePart);
            candidature.setLettreData(lettreBytes);
            candidature.setLettreNom(getFileName(lettrePart));
        }

        boolean success = candidatureDAO.save(candidature);
        if (success) {
            session.setAttribute("success", "Candidature envoyée avec succès !");
        } else {
            session.setAttribute("error", "Erreur lors de l'enregistrement.");
        }

    } catch (Exception e) {
        e.printStackTrace();
        session.setAttribute("error", "Erreur : " + e.getMessage());
    }

    response.sendRedirect(request.getContextPath() + "/OffreServlet?action=detail&id=" + offreId);
    }

    // Méthode utilitaire : lit les bytes d'un Part
    private byte[] readPartBytes(Part part) throws IOException {
    try (InputStream is = part.getInputStream()) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int nRead;
        byte[] data = new byte[4096];
        while ((nRead = is.read(data, 0, data.length)) != -1) {
            buffer.write(data, 0, nRead);
        }
        buffer.flush();
        return buffer.toByteArray();
    }
    }

    // Méthode existante pour extraire le nom du fichier
    private String getFileName(Part part) {
    String contentDisp = part.getHeader("content-disposition");
    for (String token : contentDisp.split(";")) {
        if (token.trim().startsWith("filename")) {
            return token.substring(token.indexOf("=") + 2, token.length() - 1);
        }
    }
    return "inconnu";
}
    
    //    Afficher les candidatures reçues
    private void afficherCandidaturesRecues(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
            HttpSession session = request.getSession(false);
             if (session == null || !"entreprise".equals(session.getAttribute("userType"))) {
                response.sendRedirect("login.jsp");
                return;
                }
            Long entrepriseId = (Long) session.getAttribute("userId");
            try {
                List<Candidature> candidatures = candidatureDAO.findByEntrepriseId(entrepriseId);
                request.setAttribute("candidatures", candidatures);
                request.getRequestDispatcher("/WEB-INF/vues/candidatures-recues.jsp").forward(request, response);
                } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect(request.getContextPath() + "/dashboard");
            }
    }
    
private void retenirCandidature(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    HttpSession session = request.getSession(false);
    if (session == null || !"entreprise".equals(session.getAttribute("userType"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    Long candidatureId = Long.parseLong(request.getParameter("id"));
    try {
        candidatureDAO.updateStatus(candidatureId, "RETENUE");
        session.setAttribute("success", "Candidature retenue !");
        notifierEtudiant(request, candidatureId, "RETENUE");
    } catch (Exception e) {
        session.setAttribute("error", "Erreur : " + e.getMessage());
    }
    response.sendRedirect(request.getContextPath() + "/OffreServlet?action=candidaturesRecues");
}

private void refuserCandidature(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    HttpSession session = request.getSession(false);
    if (session == null || !"entreprise".equals(session.getAttribute("userType"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    Long candidatureId = Long.parseLong(request.getParameter("id"));
    try {
        candidatureDAO.updateStatus(candidatureId, "REFUSEE");
        session.setAttribute("success", "Candidature refusée !");
        notifierEtudiant(request, candidatureId, "REFUSEE");
    } catch (Exception e) {
        session.setAttribute("error", "Erreur : " + e.getMessage());
    }
    response.sendRedirect(request.getContextPath() + "/OffreServlet?action=candidaturesRecues");
}
    
    
    private void notifierEtudiant(HttpServletRequest request, Long candidatureId, String type) {
    try {
        Candidature candidature = candidatureDAO.findById(candidatureId);
        if (candidature == null) return;
        Long etudiantId = candidature.getEtudiantId();
        Long offreId = candidature.getOffreId();
        // Récupérer le titre de l'offre
        OffreStage offre = offreDAO.findById(offreId);
        String titreOffre = (offre != null) ? offre.getTitre() : "Inconnue";

        String message;
        if ("RETENUE".equals(type)) {
            message = "Votre candidature pour l'offre \"" + titreOffre + "\" a été retenue. Félicitations !";
        } else {
            message = "Votre candidature pour l'offre \"" + titreOffre + "\" n'a malheureusement pas été retenue.";
        }

        Notification notif = new Notification();
        notif.setEtudiantId(etudiantId);
        notif.setMessage(message);
        notif.setType("CANDIDATURE_" + type); // "CANDIDATURE_RETENUE" ou "CANDIDATURE_REFUSEE"
        notif.setReferenceId(candidatureId);
        
        NotificationDAO notificationDAO = new NotificationDAO();
        notificationDAO.save(notif);
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
      
      
}