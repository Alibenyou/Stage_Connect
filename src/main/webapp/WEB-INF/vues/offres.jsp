<%-- 
    Document   : offres
    Created on : 3 juin 2026, 23:34:34
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, beans.OffreStage" %>
<%
    // Cette page est accessible uniquement via le servlet (dans WEB-INF)
    List<OffreStage> offres = (List<OffreStage>) request.getAttribute("offres");
    if (offres == null) {
        offres = new java.util.ArrayList<>();
    }
    
    // Messages flash éventuels
    String flashSuccess = (String) session.getAttribute("success");
    if (flashSuccess != null) {
        session.removeAttribute("success");
    }
    String flashError = (String) session.getAttribute("error");
    if (flashError != null) {
        session.removeAttribute("error");
    }
    
    // Déterminer si l'utilisateur est connecté en tant qu'étudiant
    boolean isEtudiant = session != null && "etudiant".equals(session.getAttribute("userType"));
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Offres de stage - StageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        body { background: #f8fafc; font-family: 'Segoe UI', sans-serif; }
        .navbar { background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        .navbar-brand { font-weight: bold; color: #2563eb !important; }
        .main-content { padding: 30px; }
        .card-offre { border: none; border-radius: 15px; box-shadow: 0 5px 15px rgba(0,0,0,0.05); transition: transform 0.2s; }
        .card-offre:hover { transform: translateY(-3px); }
        .badge-status { font-size: 0.8rem; }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard">
                <i class="fas fa-briefcase"></i> StageConnect
            </a>
            <div class="d-flex">
                <% if (isEtudiant) { %>
                    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-outline-primary me-2">
                        <i class="fas fa-tachometer-alt"></i> Dashboard
                    </a>
                <% } else { %>
                    <a href="${pageContext.request.contextPath}/login.jsp" class="btn btn-outline-primary me-2">Se connecter</a>
                <% } %>
            </div>
        </div>
    </nav>

    <div class="container main-content">
        <h2 class="mb-4"><i class="fas fa-search"></i> Offres de stage disponibles</h2>

        <% if (flashSuccess != null) { %>
            <div class="alert alert-success"><i class="fas fa-check-circle"></i> <%= flashSuccess %></div>
        <% } %>
        <% if (flashError != null) { %>
            <div class="alert alert-danger"><i class="fas fa-exclamation-circle"></i> <%= flashError %></div>
        <% } %>

        <% if (offres.isEmpty()) { %>
            <div class="alert alert-info">Aucune offre de stage pour le moment.</div>
        <% } else { %>
            <div class="row g-4">
                <% for (OffreStage offre : offres) { %>
                    <div class="col-md-6">
                        <div class="card card-offre p-3">
                            <h5><%= offre.getTitre() %></h5>
                            <p class="text-muted"><%= offre.getDescription().substring(0, Math.min(offre.getDescription().length(), 100)) %>...</p>
                            <div class="d-flex justify-content-between align-items-center">
                                <small>
                                    <i class="fas fa-clock"></i> <%= offre.getDureeMois() %> mois | 
                                    <i class="fas fa-money-bill"></i> <%= offre.getRemunerationFcfa() %> FCFA
                                </small>
                                <span class="badge bg-success badge-status"><%= offre.getStatus() %></span>
                            </div>
                            <a href="${pageContext.request.contextPath}/OffreServlet?action=detail&id=<%= offre.getId() %>" 
                               class="btn btn-outline-primary mt-3">Voir détails</a>
                        </div>
                    </div>
                <% } %>
            </div>
        <% } %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
