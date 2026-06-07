<%-- 
    Document   : mes-offres
    Created on : 3 juin 2026, 23:27:22
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, beans.OffreStage" %>
<%
    // Vérification sécurité
    if (session == null || !"entreprise".equals(session.getAttribute("userType"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    
    List<OffreStage> offres = (List<OffreStage>) request.getAttribute("offres");
    if (offres == null) {
        offres = new java.util.ArrayList<>();
    }
    
    // Message flash
    String flashSuccess = (String) session.getAttribute("success");
    if (flashSuccess != null) {
        session.removeAttribute("success");
    }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mes offres - StageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        body { background: #f8fafc; font-family: 'Segoe UI', sans-serif; }
        .navbar { background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        .navbar-brand { font-weight: bold; color: #2563eb !important; }
        .main-content { padding: 30px; }
        .card { border: none; border-radius: 15px; box-shadow: 0 5px 15px rgba(0,0,0,0.05); }
        .btn-warning { background: #f59e0b; border: none; border-radius: 20px; padding: 8px 20px; color: white; }
        .btn-warning:hover { background: #d97706; color: white; }
        .table-hover tbody tr:hover { background-color: #f1f5f9; }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard">
                <i class="fas fa-building"></i> StageConnect
            </a>
            <div class="d-flex">
                <a href="${pageContext.request.contextPath}/OffreServlet?action=publier" class="btn btn-warning me-2">
                    <i class="fas fa-plus"></i> Nouvelle offre
                </a>
                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-outline-secondary">
                    <i class="fas fa-arrow-left"></i> Retour
                </a>
            </div>
        </div>
    </nav>

    <div class="container main-content">
        <h2 class="mb-4"><i class="fas fa-list-alt"></i> Mes offres de stage</h2>

        <% if (flashSuccess != null) { %>
            <div class="alert alert-success"><i class="fas fa-check-circle"></i> <%= flashSuccess %></div>
        <% } %>

        <% if (offres.isEmpty()) { %>
            <div class="alert alert-info">Aucune offre publiée pour le moment.</div>
        <% } else { %>
            <div class="card">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead class="table-light">
                            <tr>
                                <th>Titre</th>
                                <th>Durée</th>
                                <th>Postes</th>
                                <th>Date limite</th>
                                <th>Statut</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for (OffreStage offre : offres) { %>
                                <tr>
                                    <td><strong><%= offre.getTitre() %></strong></td>
                                    <td><%= offre.getDureeMois() %> mois</td>
                                    <td><%= offre.getNbPostes() %></td>
                                    <td><%= offre.getDateLimite() %></td>
                                    <td>
                                        <span class="badge bg-<%= "OUVERTE".equals(offre.getStatus()) ? "success" : "secondary" %>">
                                            <%= offre.getStatus() %>
                                        </span>
                                    </td>
                                    <td>
                                        <a href="#" class="btn btn-sm btn-outline-primary" title="Voir les détails">
                                            <i class="fas fa-eye"></i>
                                        </a>
                                        <a href="#" class="btn btn-sm btn-outline-danger" title="Fermer l'offre">
                                            <i class="fas fa-times"></i>
                                        </a>
                                    </td>
                                </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        <% } %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
