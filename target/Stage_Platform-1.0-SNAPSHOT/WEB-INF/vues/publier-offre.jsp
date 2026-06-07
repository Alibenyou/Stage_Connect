<%-- 
    Document   : publier-offre
    Created on : 3 juin 2026, 22:44:25
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Vérification rapide que l'utilisateur est bien une entreprise
    if (session == null || !"entreprise".equals(session.getAttribute("userType"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Publier une offre - StageConnect</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
        <style>
            body {
                background: #f8fafc;
                font-family: 'Segoe UI', sans-serif;
            }
            .container {
                max-width: 700px;
                margin-top: 50px;
            }
            .card {
                border: none;
                border-radius: 15px;
                box-shadow: 0 5px 15px rgba(0,0,0,0.05);
            }
            .card-header {
                background: linear-gradient(135deg, #f59e0b, #d97706);
                color: white;
                border-radius: 15px 15px 0 0;
            }
            .btn-warning {
                background: #f59e0b;
                border: none;
                border-radius: 20px;
                padding: 8px 25px;
                color: white;
            }
            .btn-warning:hover {
                background: #d97706;
            }
        </style>
    </head>
    <body>
        <div class="container">
            <div class="card">
                <div class="card-header">
                    <h3><i class="fas fa-bullhorn"></i> Publier une nouvelle offre de stage</h3>
                </div>
                <div class="card-body">
                    <% if (request.getAttribute("error") != null) { %>
                    <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                    <% } %>
                    <% if (request.getAttribute("success") != null) { %>
                    <div class="alert alert-success"><%= request.getAttribute("success") %></div>
                    <% } %>

                    <form action="${pageContext.request.contextPath}/OffreServlet" method="post">
                        <input type="hidden" name="action" value="publier">

                        <div class="mb-3">
                            <label for="titre" class="form-label">Titre du poste</label>
                            <input type="text" class="form-control" id="titre" name="titre" required>
                        </div>

                        <div class="mb-3">
                            <label for="description" class="form-label">Description</label>
                            <textarea class="form-control" id="description" name="description" rows="5" required></textarea>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label for="duree_mois" class="form-label">Durée (mois)</label>
                                <input type="number" class="form-control" id="duree_mois" name="duree_mois" min="1" required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label for="remuneration_fcfa" class="form-label">Rémunération (FCFA)</label>
                                <input type="number" class="form-control" id="remuneration_fcfa" name="remuneration_fcfa" step="0.01" value="0">
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label for="date_limite" class="form-label">Date limite</label>
                                <input type="date" class="form-control" id="date_limite" name="date_limite" required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label for="nb_postes" class="form-label">Nombre de postes</label>
                                <input type="number" class="form-control" id="nb_postes" name="nb_postes" min="1" value="1">
                            </div>
                        </div>

                        <button type="submit" class="btn btn-warning"><i class="fas fa-paper-plane"></i> Publier l'offre</button>
                        <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-outline-secondary ms-2">Retour</a>
                    </form>
                </div>
            </div>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
