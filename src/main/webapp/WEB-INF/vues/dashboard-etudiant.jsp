<%-- 
    Document   : dashboard-etudiant.jsp
    Created on : 23 mai 2026, 21:58:10
    Author     : ALI
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="beans.Etudiant, java.util.List, beans.Notification" %>
<%
    if (session == null || session.getAttribute("user") == null || !"etudiant".equals(session.getAttribute("userType"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    Etudiant etudiant = (Etudiant) session.getAttribute("user");
    
    // Récupération depuis la session (stockées par DashboardServlet)
    List<Notification> notifs = (List<Notification>) session.getAttribute("notifications");
    Integer nonLues = (Integer) session.getAttribute("nonLues");
    if (nonLues == null) nonLues = 0;
    
    // Nettoyage immédiat pour ne pas conserver de vieilles données
    session.removeAttribute("notifications");
    session.removeAttribute("nonLues");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard Étudiant - StageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        :root {
            --primary-color: #2563eb;
            --secondary-color: #1e40af;
            --accent-color: #f59e0b;
        }
        body { background: #f8fafc; font-family: 'Segoe UI', sans-serif; }
        .navbar { background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        .navbar-brand { font-weight: bold; color: var(--primary-color) !important; font-size: 1.5rem; }
        .sidebar { background: white; min-height: calc(100vh - 56px); box-shadow: 2px 0 10px rgba(0,0,0,0.05); padding-top: 20px; }
        .sidebar .nav-link { color: #1e293b; font-weight: 500; padding: 10px 20px; margin: 5px 0; border-radius: 8px; transition: all 0.2s; }
        .sidebar .nav-link:hover, .sidebar .nav-link.active { background: var(--primary-color); color: white; }
        .main-content { padding: 30px; }
        .card { border: none; border-radius: 15px; box-shadow: 0 5px 15px rgba(0,0,0,0.05); transition: transform 0.2s; }
        .card:hover { transform: translateY(-3px); }
        .welcome-banner { background: linear-gradient(135deg, var(--primary-color), var(--secondary-color)); color: white; border-radius: 15px; padding: 25px; margin-bottom: 25px; }
        .btn-primary { background: var(--primary-color); border: none; border-radius: 20px; padding: 8px 20px; }
        .btn-primary:hover { background: var(--secondary-color); }
        .stat-icon { font-size: 2rem; color: var(--primary-color); }
    </style>
</head>
<body>
    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard">
                <i class="fas fa-briefcase"></i> StageConnect
            </a>
            <div class="d-flex align-items-center">
                <span class="me-3">Bonjour, <strong><%= etudiant.getPrenom() %></strong></span>
                <a href="${pageContext.request.contextPath}/ProfileServlet" class="btn btn-outline-primary me-2"><i class="fas fa-user-edit"></i> Profil</a>
                <a href="${pageContext.request.contextPath}/LogoutServlet" class="btn btn-outline-danger"><i class="fas fa-sign-out-alt"></i> Déconnexion</a>
            </div>
        </div>
    </nav>

    <div class="container-fluid">
        <div class="row">
            <!-- Sidebar -->
            <div class="col-md-2 sidebar d-none d-md-block">
                <ul class="nav flex-column">
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/dashboard">
                            <i class="fas fa-tachometer-alt"></i> Tableau de bord
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/OffreServlet?action=list">
                            <i class="fas fa-search"></i> Offres de stage
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/OffreServlet?action=mesCandidatures">
                            <i class="fas fa-file-alt"></i> Mes candidatures
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="#">
                            <i class="fas fa-heart"></i> Mes favoris
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/ProfileServlet">
                            <i class="fas fa-cog"></i> Paramètres
                        </a>
                    </li>
                </ul>
            </div>

            <!-- Main Content -->
            <div class="col-md-10 main-content">
                <!-- Message de bienvenue -->
                <div class="welcome-banner">
                    <h3><i class="fas fa-graduation-cap"></i> Bienvenue, <%= etudiant.getPrenom() %> <%= etudiant.getNom() %></h3>
                    <p class="mb-0">Matricule : <%= etudiant.getMatricule() %> | Filière : <%= etudiant.getFiliere() %> | Niveau : <%= etudiant.getNiveau() %></p>
                </div>

                <!-- Notifications -->
                <div class="card mb-4">
                    <div class="card-header d-flex justify-content-between align-items-center">
                        <h5 class="mb-0"><i class="fas fa-bell"></i> Notifications</h5>
                        <% if (nonLues != null && nonLues > 0) { %>
                            <span class="badge bg-danger rounded-pill"><%= nonLues %></span>
                        <% } %>
                    </div>
                    <div class="card-body" style="max-height: 300px; overflow-y: auto;">
                        <% if (notifs == null || notifs.isEmpty()) { %>
                            <p class="text-muted">Aucune notification</p>
                        <% } else { 
                            for (Notification n : notifs) { 
                                String bg = n.isLu() ? "" : "bg-light fw-bold";
                        %>
                            <div class="d-flex justify-content-between align-items-center border-bottom py-2 <%= bg %>">
                                <div>
                                    <small class="text-muted"><%= n.getDateCreation() %></small><br>
                                    <%= n.getMessage() %>
                                </div>
                                <% if (!n.isLu()) { %>
                                    <a href="${pageContext.request.contextPath}/NotificationServlet?action=marquerLue&id=<%= n.getId() %>" 
                                       class="btn btn-sm btn-outline-success" title="Marquer comme lue">
                                        <i class="fas fa-check"></i>
                                    </a>
                                <% } %>
                            </div>
                        <% } } %>
                    </div>
                </div>

                <!-- Cartes statistiques -->
                <div class="row g-4">
                    <div class="col-md-4">
                        <div class="card p-3">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h5 class="card-title">Offres disponibles</h5>
                                    <h2 class="text-primary">12</h2>
                                </div>
                                <div class="stat-icon">
                                    <i class="fas fa-briefcase"></i>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="card p-3">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h5 class="card-title">Candidatures envoyées</h5>
                                    <h2 class="text-warning">3</h2>
                                </div>
                                <div class="stat-icon">
                                    <i class="fas fa-paper-plane"></i>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="card p-3">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h5 class="card-title">Favoris</h5>
                                    <h2 class="text-danger">5</h2>
                                </div>
                                <div class="stat-icon">
                                    <i class="fas fa-heart"></i>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Dernières offres -->
                <h4 class="mt-4"><i class="fas fa-clock"></i> Offres récentes</h4>
                <div class="card p-3">
                    <ul class="list-group list-group-flush">
                        <li class="list-group-item d-flex justify-content-between align-items-center">
                            Stage Développeur Java - Entreprise XYZ
                            <span class="badge bg-primary rounded-pill">Nouveau</span>
                        </li>
                        <li class="list-group-item d-flex justify-content-between align-items-center">
                            Stage Data Analyst - ABC Corp
                            <span class="badge bg-secondary rounded-pill">Il y a 2 jours</span>
                        </li>
                        <li class="list-group-item d-flex justify-content-between align-items-center">
                            Stage Marketing Digital - MarketPro
                            <span class="badge bg-secondary rounded-pill">Il y a 3 jours</span>
                        </li>
                    </ul>
                    <a href="${pageContext.request.contextPath}/OffreServlet?action=list" class="btn btn-primary mt-3">Voir toutes les offres</a>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>