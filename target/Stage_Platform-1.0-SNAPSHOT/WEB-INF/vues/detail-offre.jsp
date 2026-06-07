<%-- 
    Document   : detail-offre
    Created on : 3 juin 2026, 23:36:56
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="beans.OffreStage" %>
<%
    OffreStage offre = (OffreStage) request.getAttribute("offre");
    if (offre == null) {
        response.sendRedirect(request.getContextPath() + "/OffreServlet?action=list");
        return;
    }
    
    boolean isEtudiant = session != null && "etudiant".equals(session.getAttribute("userType"));
    Boolean dejaPostule = (Boolean) request.getAttribute("dejaPostule");
    if (dejaPostule == null) dejaPostule = false;
    
    // Messages flash
    String flashSuccess = (String) session.getAttribute("success");
    if (flashSuccess != null) { session.removeAttribute("success"); }
    String flashError = (String) session.getAttribute("error");
    if (flashError != null) { session.removeAttribute("error"); }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= offre.getTitre() %> - StageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        body { background: #f8fafc; font-family: 'Segoe UI', sans-serif; }
        .container { max-width: 800px; margin-top: 30px; }
        .card { border: none; border-radius: 15px; box-shadow: 0 5px 15px rgba(0,0,0,0.05); }
        .btn-primary { background: #2563eb; border: none; border-radius: 20px; padding: 8px 25px; }
        .btn-success { background: #10b981; border: none; border-radius: 20px; padding: 8px 25px; }
    </style>
</head>
<body>
    <div class="container">
        <div class="card p-4">
            <h2><%= offre.getTitre() %></h2>
            <p><strong>Entreprise :</strong> (nom à récupérer plus tard)</p>
            <p><%= offre.getDescription() %></p>
            <hr>
            <div class="row">
                <div class="col-md-6">
                    <p><i class="fas fa-clock"></i> Durée : <%= offre.getDureeMois() %> mois</p>
                    <p><i class="fas fa-money-bill"></i> Rémunération : <%= offre.getRemunerationFcfa() %> FCFA</p>
                </div>
                <div class="col-md-6">
                    <p><i class="fas fa-calendar"></i> Date limite : <%= offre.getDateLimite() %></p>
                    <p><i class="fas fa-users"></i> Nombre de postes : <%= offre.getNbPostes() %></p>
                </div>
            </div>

            <% if (flashSuccess != null) { %>
                <div class="alert alert-success"><i class="fas fa-check-circle"></i> <%= flashSuccess %></div>
            <% } %>
            <% if (flashError != null) { %>
                <div class="alert alert-danger"><i class="fas fa-exclamation-circle"></i> <%= flashError %></div>
            <% } %>

            <% if (isEtudiant) { %>
                <% if (dejaPostule) { %>
                    <div class="alert alert-info">Vous avez déjà postulé à cette offre.</div>
                <% } else { %>
                    <h5 class="mt-4">Postuler</h5>
                <form action="${pageContext.request.contextPath}/OffreServlet" method="post" enctype="multipart/form-data">
                    <input type="hidden" name="action" value="postuler">
                    <input type="hidden" name="offreId" value="<%= offre.getId() %>">
    
                  <div class="mb-3">
                    <label class="form-label">CV (PDF ou Word)</label>
                    <input type="file" class="form-control" name="cvFilename" accept=".pdf,.doc,.docx" required>
                  </div>
                    <div class="mb-3">
                    <label class="form-label">Lettre de motivation (PDF ou Word)</label>
                    <input type="file" class="form-control" name="lettreMotivation" accept=".pdf,.doc,.docx">
                    </div>
    
                    <button type="submit" class="btn btn-success">Envoyer ma candidature</button>
                </form>
                <% } %>
            <% } else { %>
                <div class="alert alert-warning mt-3">Connectez-vous en tant qu'étudiant pour postuler.</div>
            <% } %>

            <a href="${pageContext.request.contextPath}/OffreServlet?action=list" class="btn btn-outline-secondary mt-3">
                <i class="fas fa-arrow-left"></i> Retour aux offres
            </a>
        </div>
    </div>
</body>
</html>
