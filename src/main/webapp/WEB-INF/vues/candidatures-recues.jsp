<%-- 
    Document   : candidatures-recues
    Created on : 5 juin 2026, 07:35:39
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, beans.Candidature" %>
<%
    if (session == null || !"entreprise".equals(session.getAttribute("userType"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    List<Candidature> candidatures = (List<Candidature>) request.getAttribute("candidatures");
    if (candidatures == null) candidatures = new java.util.ArrayList<>();
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Candidatures reçues - StageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <div class="container mt-4">
        <h2>Candidatures reçues</h2>
        <% if (candidatures.isEmpty()) { %>
            <div class="alert alert-info">Aucune candidature pour le moment.</div>
        <% } else { %>
            <table class="table table-hover bg-white rounded shadow-sm">
                <thead class="table-light">
                    <tr>
                        <th>Offre</th>
                        <th>Étudiant</th>
                        <th>Date</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Candidature c : candidatures) { %>
                        <tr>
                            <td><%= c.getOffreId() %></td> <!-- Idéalement jointure pour le titre -->
                            <td><%= c.getEtudiantId() %></td>
                            <td><%= c.getDateCandidature() %></td>
                            <td><span class="badge bg-<%= "RETENUE".equals(c.getStatus()) ? "success" : "SOUMISE".equals(c.getStatus()) ? "warning" : "danger" %>"><%= c.getStatus() %></span></td>
                            <td>
                             <a href="${pageContext.request.contextPath}/FichierServlet?candidatureId=<%= c.getId() %>&type=cv" 
                                class="btn btn-sm btn-outline-primary" target="_blank">
                                <i class="fas fa-file-pdf"></i> CV
                             </a>
                             <a href="${pageContext.request.contextPath}/FichierServlet?candidatureId=<%= c.getId() %>&type=lettre" 
                                class="btn btn-sm btn-outline-secondary" target="_blank">
                                <i class="fas fa-file-alt"></i> Lettre
                             </a>
                             <a href="${pageContext.request.contextPath}/OffreServlet?action=retenirCandidature&id=<%= c.getId() %>" class="btn btn-sm btn-success">Retenir</a>
                             <a href="${pageContext.request.contextPath}/OffreServlet?action=refuserCandidature&id=<%= c.getId() %>" class="btn btn-sm btn-danger">Refuser</a>
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        <% } %>
        <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">Retour</a>
    </div>
</body>
</html>
